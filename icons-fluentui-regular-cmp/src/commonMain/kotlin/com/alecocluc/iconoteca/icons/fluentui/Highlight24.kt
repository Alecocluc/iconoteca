package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Highlight24: ImageVector
    get() {
        if (_Highlight24 != null) {
            return _Highlight24!!
        }
        _Highlight24 = ImageVector.Builder(
            name = "Highlight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.26f, 2f)
                curveToRelative(0.38f, 0f, 0.7f, 0.29f, 0.74f, 0.65f)
                verticalLineToRelative(4.6f)
                curveToRelative(0f, 1.16f, -0.87f, 2.11f, -2f, 2.24f)
                verticalLineToRelative(2.26f)
                curveToRelative(0f, 1.19f, -0.92f, 2.16f, -2.1f, 2.24f)
                horizontalLineToRelative(-0.4f)
                verticalLineToRelative(2.8f)
                curveToRelative(0f, 0.81f, -0.44f, 1.56f, -1.14f, 1.96f)
                lineToRelative(-0.15f, 0.08f)
                lineToRelative(-6.64f, 3.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -0.58f)
                verticalLineTo(14f)
                horizontalLineToRelative(-0.26f)
                curveToRelative(-1.2f, 0f, -2.17f, -0.93f, -2.24f, -2.1f)
                lineTo(5f, 11.75f)
                verticalLineTo(9.49f)
                arcTo(2.25f, 2.25f, 0f, false, true, 3f, 7.4f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, -0.1f)
                verticalLineToRelative(4.6f)
                curveToRelative(0f, 0.38f, 0.28f, 0.7f, 0.65f, 0.74f)
                lineToRelative(0.1f, 0.01f)
                horizontalLineToRelative(13.5f)
                curveToRelative(0.38f, 0f, 0.7f, -0.28f, 0.75f, -0.65f)
                verticalLineToRelative(-4.6f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.76f, -0.75f)
                close()
                moveTo(15f, 14f)
                horizontalLineTo(9f)
                verticalLineToRelative(6.07f)
                lineToRelative(5.57f, -2.6f)
                curveToRelative(0.23f, -0.11f, 0.39f, -0.33f, 0.42f, -0.57f)
                lineToRelative(0.01f, -0.11f)
                verticalLineToRelative(-2.8f)
                close()
                moveToRelative(2.5f, -4.5f)
                horizontalLineToRelative(-11f)
                verticalLineToRelative(2.25f)
                curveToRelative(0f, 0.38f, 0.28f, 0.69f, 0.65f, 0.74f)
                horizontalLineToRelative(9.6f)
                curveToRelative(0.38f, 0f, 0.7f, -0.28f, 0.75f, -0.64f)
                verticalLineTo(9.5f)
                close()
            }
        }.build()
        return _Highlight24!!
    }

@Suppress("ObjectPropertyName")
private var _Highlight24: ImageVector? = null
