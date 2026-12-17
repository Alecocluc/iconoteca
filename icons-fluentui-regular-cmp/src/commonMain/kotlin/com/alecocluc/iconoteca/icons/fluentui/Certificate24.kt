package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Certificate24: ImageVector
    get() {
        if (_Certificate24 != null) {
            return _Certificate24!!
        }
        _Certificate24 = ImageVector.Builder(
            name = "Certificate24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 5.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4.75f, 3f)
                horizontalLineToRelative(14.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 22f, 5.75f)
                verticalLineToRelative(9.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 19.25f, 18f)
                horizontalLineTo(10f)
                verticalLineToRelative(-1f)
                arcToRelative(5f, 5f, 0f, false, false, 0.33f, -0.5f)
                horizontalLineToRelative(8.92f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-9.5f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(4.75f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(3.92f)
                curveToRelative(-0.59f, 0.34f, -1.1f, 0.8f, -1.5f, 1.33f)
                verticalLineTo(5.75f)
                close()
                moveTo(6.75f, 7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(6.75f)
                close()
                moveToRelative(6f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-4.5f)
                close()
                moveTo(6f, 10f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(3f, 8f)
                arcToRelative(4.98f, 4.98f, 0f, false, true, -6f, 0f)
                verticalLineToRelative(3.25f)
                curveToRelative(0f, 0.57f, 0.6f, 0.92f, 1.09f, 0.67f)
                lineToRelative(0.09f, -0.06f)
                lineTo(6f, 20.6f)
                lineToRelative(1.82f, 1.27f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.17f, -0.5f)
                verticalLineToRelative(-0.11f)
                lineTo(9f, 18f)
                close()
            }
        }.build()
        return _Certificate24!!
    }

@Suppress("ObjectPropertyName")
private var _Certificate24: ImageVector? = null
