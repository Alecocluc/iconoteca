package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CloudArrowDown32: ImageVector
    get() {
        if (_CloudArrowDown32 != null) {
            return _CloudArrowDown32!!
        }
        _CloudArrowDown32 = ImageVector.Builder(
            name = "CloudArrowDown32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.85f, 5.74f)
                arcTo(7.64f, 7.64f, 0f, false, true, 16f, 3f)
                curveToRelative(1.7f, 0f, 3.68f, 0.56f, 5.26f, 1.85f)
                arcToRelative(7.46f, 7.46f, 0f, false, true, 2.7f, 5.2f)
                curveToRelative(1.37f, 0.17f, 2.7f, 0.69f, 3.78f, 1.51f)
                arcTo(5.55f, 5.55f, 0f, false, true, 30f, 16f)
                curveToRelative(0f, 0.46f, -0.04f, 0.91f, -0.12f, 1.34f)
                arcTo(8.99f, 8.99f, 0f, false, false, 13.5f, 22f)
                horizontalLineTo(9f)
                curveToRelative(-2.7f, 0f, -4.52f, -0.82f, -5.63f, -2.1f)
                arcTo(5.9f, 5.9f, 0f, false, true, 2f, 16f)
                curveToRelative(0f, -2.36f, 1.93f, -5.53f, 6.06f, -5.95f)
                arcToRelative(8.4f, 8.4f, 0f, false, true, 1.8f, -4.3f)
                close()
                moveTo(30f, 22.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, -15f, 0f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 15f, 0f)
                close()
                moveToRelative(-11.78f, 1.28f)
                lineToRelative(4f, 4f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(4f, -4f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-2.72f, 2.72f)
                verticalLineToRelative(-7.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(7.69f)
                lineToRelative(-2.72f, -2.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                close()
            }
        }.build()
        return _CloudArrowDown32!!
    }

@Suppress("ObjectPropertyName")
private var _CloudArrowDown32: ImageVector? = null
