package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Blur24: ImageVector
    get() {
        if (_Blur24 != null) {
            return _Blur24!!
        }
        _Blur24 = ImageVector.Builder(
            name = "Blur24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 12f)
                arcToRelative(9f, 9f, 0f, false, true, 13.98f, -7.5f)
                horizontalLineTo(12f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, 0f, 15f)
                verticalLineTo(18f)
                horizontalLineToRelative(6.7f)
                arcTo(9f, 9f, 0f, false, true, 3f, 12f)
                close()
                moveToRelative(15.23f, -6.5f)
                horizontalLineTo(12f)
                verticalLineTo(7f)
                horizontalLineToRelative(7.48f)
                arcToRelative(9.05f, 9.05f, 0f, false, false, -1.25f, -1.5f)
                close()
                moveTo(12f, 8f)
                horizontalLineToRelative(8.06f)
                curveToRelative(0.24f, 0.48f, 0.44f, 0.98f, 0.59f, 1.5f)
                horizontalLineTo(12f)
                verticalLineTo(8f)
                close()
                moveToRelative(8.88f, 2.5f)
                horizontalLineTo(12f)
                verticalLineTo(12f)
                horizontalLineToRelative(9f)
                curveToRelative(0f, -0.51f, -0.04f, -1.01f, -0.12f, -1.5f)
                close()
                moveTo(12f, 13f)
                horizontalLineToRelative(8.95f)
                arcToRelative(8.96f, 8.96f, 0f, false, true, -0.3f, 1.5f)
                horizontalLineTo(12f)
                verticalLineTo(13f)
                close()
                moveToRelative(8.3f, 2.5f)
                horizontalLineTo(12f)
                verticalLineTo(17f)
                horizontalLineToRelative(7.48f)
                curveToRelative(0.32f, -0.47f, 0.6f, -0.97f, 0.81f, -1.5f)
                close()
            }
        }.build()
        return _Blur24!!
    }

@Suppress("ObjectPropertyName")
private var _Blur24: ImageVector? = null
