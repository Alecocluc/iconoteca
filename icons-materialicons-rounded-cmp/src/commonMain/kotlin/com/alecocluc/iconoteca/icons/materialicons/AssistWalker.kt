package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.AssistWalker: ImageVector
    get() {
        if (_AssistWalker != null) {
            return _AssistWalker!!
        }
        _AssistWalker = ImageVector.Builder(
            name = "AssistWalker",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 4.5f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(19.77f, 17.72f)
                lineToRelative(-0.64f, -6.37f)
                arcTo(1.49f, 1.49f, 0f, false, false, 17.64f, 10f)
                horizontalLineTo(16f)
                curveToRelative(-1.5f, -0.02f, -2.86f, -0.54f, -3.76f, -1.44f)
                lineToRelative(-2f, -1.98f)
                arcTo(1.95f, 1.95f, 0f, false, false, 8.83f, 6f)
                curveToRelative(-0.51f, 0f, -1.02f, 0.2f, -1.41f, 0.59f)
                lineTo(4.08f, 9.91f)
                curveToRelative(-0.53f, 0.68f, -0.51f, 1.57f, -0.21f, 2.13f)
                lineToRelative(1.43f, 2.8f)
                lineToRelative(-2.55f, 3.26f)
                arcToRelative(1f, 1f, 0f, false, false, 0.17f, 1.4f)
                curveToRelative(0.44f, 0.34f, 1.07f, 0.26f, 1.41f, -0.17f)
                lineToRelative(2.56f, -3.29f)
                curveToRelative(0.33f, -0.42f, 0.47f, -0.95f, 0.41f, -1.48f)
                lineToRelative(-0.07f, -0.53f)
                lineToRelative(0.77f, 0.72f)
                verticalLineTo(19f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-4.29f)
                curveToRelative(0f, -0.53f, -0.21f, -1.04f, -0.59f, -1.41f)
                lineToRelative(-1.53f, -1.53f)
                lineToRelative(2.36f, -2.36f)
                curveToRelative(0.94f, 0.94f, 1.72f, 1.82f, 3.59f, 2.32f)
                lineToRelative(-0.75f, 7.46f)
                curveToRelative(-0.04f, 0.44f, 0.3f, 0.83f, 0.75f, 0.83f)
                curveToRelative(0.38f, 0f, 0.7f, -0.29f, 0.75f, -0.66f)
                lineToRelative(0.33f, -2.84f)
                horizontalLineToRelative(3.18f)
                lineToRelative(0.14f, 1.22f)
                curveToRelative(-0.44f, 0.26f, -0.73f, 0.74f, -0.73f, 1.28f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                reflectiveCurveToRelative(1.5f, -0.67f, 1.5f, -1.5f)
                curveToRelative(0f, -0.56f, -0.29f, -1.04f, -0.73f, -1.3f)
                close()
                moveTo(15.09f, 15f)
                lineToRelative(0.41f, -3.5f)
                horizontalLineToRelative(2f)
                lineToRelative(0.41f, 3.5f)
                horizontalLineToRelative(-2.82f)
                close()
            }
        }.build()
        return _AssistWalker!!
    }

@Suppress("ObjectPropertyName")
private var _AssistWalker: ImageVector? = null
