package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.AssuredWorkload: ImageVector
    get() {
        if (_AssuredWorkload != null) {
            return _AssuredWorkload!!
        }
        _AssuredWorkload = ImageVector.Builder(
            name = "AssuredWorkload",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 17f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                close()
                moveToRelative(6f, 0f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                close()
                moveToRelative(9.32f, -11.34f)
                lineTo(12.9f, 1.45f)
                curveToRelative(-0.56f, -0.28f, -1.23f, -0.28f, -1.79f, 0f)
                lineTo(2.68f, 5.66f)
                curveToRelative(-0.42f, 0.21f, -0.68f, 0.64f, -0.68f, 1.1f)
                curveTo(2f, 7.45f, 2.55f, 8f, 3.24f, 8f)
                horizontalLineToRelative(17.53f)
                curveTo(21.45f, 8f, 22f, 7.45f, 22f, 6.76f)
                curveToRelative(0f, -0.46f, -0.26f, -0.89f, -0.68f, -1.1f)
                close()
                moveTo(2f, 20f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(11.4f)
                curveToRelative(-0.21f, -0.64f, -0.32f, -1.31f, -0.36f, -2f)
                horizontalLineTo(3f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                close()
                moveToRelative(17f, -7.74f)
                verticalLineTo(11f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                verticalLineToRelative(2.26f)
                lineToRelative(2f, -1f)
                close()
                moveToRelative(0.55f, 1.96f)
                lineToRelative(-3f, 1.5f)
                curveToRelative(-0.34f, 0.17f, -0.55f, 0.52f, -0.55f, 0.9f)
                verticalLineToRelative(1.93f)
                curveToRelative(0f, 2.52f, 1.71f, 4.88f, 4f, 5.45f)
                curveToRelative(2.29f, -0.57f, 4f, -2.93f, 4f, -5.45f)
                verticalLineToRelative(-1.93f)
                curveToRelative(0f, -0.38f, -0.21f, -0.73f, -0.55f, -0.89f)
                lineToRelative(-3f, -1.5f)
                arcToRelative(0.986f, 0.986f, 0f, false, false, -0.9f, -0.01f)
                close()
                moveToRelative(-0.97f, 6.08f)
                lineToRelative(-0.8f, -0.8f)
                arcToRelative(0.754f, 0.754f, 0f, false, true, 0f, -1.06f)
                curveToRelative(0.29f, -0.29f, 0.77f, -0.29f, 1.06f, 0f)
                lineToRelative(0.44f, 0.44f)
                lineToRelative(1.88f, -1.85f)
                curveToRelative(0.29f, -0.29f, 0.77f, -0.29f, 1.06f, 0f)
                curveToRelative(0.29f, 0.29f, 0.29f, 0.77f, 0f, 1.06f)
                lineToRelative(-2.23f, 2.21f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, -1.41f, 0f)
                close()
            }
        }.build()
        return _AssuredWorkload!!
    }

@Suppress("ObjectPropertyName")
private var _AssuredWorkload: ImageVector? = null
