package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Delete24: ImageVector
    get() {
        if (_Delete24 != null) {
            return _Delete24!!
        }
        _Delete24 = ImageVector.Builder(
            name = "Delete24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 5f)
                horizontalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
                moveTo(8.5f, 5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                horizontalLineToRelative(5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-1.32f)
                lineToRelative(-1.17f, 12.11f)
                arcTo(3.75f, 3.75f, 0f, false, true, 15.03f, 22f)
                horizontalLineTo(8.97f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.73f, -3.39f)
                lineTo(4.07f, 6.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineTo(8.5f)
                close()
                moveToRelative(2f, 4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-7.5f)
                close()
                moveTo(14.25f, 9f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-7.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(-7.52f, 9.47f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 2.24f, 2.03f)
                horizontalLineToRelative(6.06f)
                curveToRelative(1.15f, 0f, 2.12f, -0.88f, 2.24f, -2.03f)
                lineTo(18.42f, 6.5f)
                horizontalLineTo(5.58f)
                lineToRelative(1.15f, 11.97f)
                close()
            }
        }.build()
        return _Delete24!!
    }

@Suppress("ObjectPropertyName")
private var _Delete24: ImageVector? = null
