package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Twenty: ImageVector
    get() {
        if (_Twenty != null) {
            return _Twenty!!
        }
        _Twenty = ImageVector.Builder(
            name = "Twenty",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.97f, 0f)
                horizontalLineTo(3.03f)
                arcTo(3.03f, 3.03f, 0f, false, false, 0f, 3.03f)
                verticalLineToRelative(17.94f)
                arcTo(3.03f, 3.03f, 0f, false, false, 3.03f, 24f)
                horizontalLineToRelative(17.94f)
                arcTo(3.03f, 3.03f, 0f, false, false, 24f, 20.97f)
                verticalLineTo(3.03f)
                arcTo(3.03f, 3.03f, 0f, false, false, 20.97f, 0f)
                close()
                moveTo(4.813f, 8.936f)
                arcToRelative(2.376f, 2.376f, 0f, false, true, 2.374f, -2.375f)
                horizontalLineToRelative(4.573f)
                curveToRelative(0.067f, 0f, 0.129f, 0.04f, 0.157f, 0.103f)
                arcToRelative(0.172f, 0.172f, 0f, false, true, -0.03f, 0.185f)
                lineToRelative(-1.002f, 1.088f)
                arcToRelative(0.924f, 0.924f, 0f, false, true, -0.678f, 0.299f)
                horizontalLineTo(7.2f)
                arcToRelative(0.713f, 0.713f, 0f, false, false, -0.713f, 0.713f)
                verticalLineToRelative(1.796f)
                arcToRelative(0.418f, 0.418f, 0f, false, true, -0.418f, 0.419f)
                horizontalLineToRelative(-0.836f)
                arcToRelative(0.418f, 0.418f, 0f, false, true, -0.419f, -0.419f)
                verticalLineTo(8.936f)
                close()
                moveToRelative(14.224f, 6.128f)
                arcToRelative(2.376f, 2.376f, 0f, false, true, -2.374f, 2.375f)
                horizontalLineToRelative(-1.944f)
                arcToRelative(2.376f, 2.376f, 0f, false, true, -2.375f, -2.375f)
                verticalLineToRelative(-3.401f)
                curveToRelative(0f, -0.231f, 0.087f, -0.454f, 0.243f, -0.625f)
                lineToRelative(1.134f, -1.23f)
                arcToRelative(0.172f, 0.172f, 0f, false, true, 0.298f, 0.115f)
                verticalLineToRelative(5.13f)
                curveToRelative(0f, 0.393f, 0.32f, 0.713f, 0.713f, 0.713f)
                horizontalLineToRelative(1.92f)
                curveToRelative(0.393f, 0f, 0.713f, -0.32f, 0.713f, -0.713f)
                verticalLineTo(8.949f)
                arcToRelative(0.713f, 0.713f, 0f, false, false, -0.713f, -0.713f)
                horizontalLineToRelative(-2.233f)
                curveToRelative(-0.255f, 0f, -0.499f, 0.108f, -0.674f, 0.295f)
                lineToRelative(-6.658f, 7.235f)
                horizontalLineToRelative(4f)
                curveToRelative(0.232f, 0f, 0.419f, 0.187f, 0.419f, 0.418f)
                verticalLineToRelative(0.837f)
                arcToRelative(0.418f, 0.418f, 0f, false, true, -0.419f, 0.418f)
                horizontalLineToRelative(-5.39f)
                arcToRelative(0.886f, 0.886f, 0f, false, true, -0.886f, -0.886f)
                verticalLineToRelative(-0.443f)
                curveToRelative(0f, -0.223f, 0.083f, -0.436f, 0.234f, -0.6f)
                lineToRelative(7.465f, -8.109f)
                arcToRelative(2.603f, 2.603f, 0f, false, true, 1.916f, -0.84f)
                horizontalLineToRelative(2.235f)
                arcToRelative(2.376f, 2.376f, 0f, false, true, 2.375f, 2.375f)
                verticalLineToRelative(6.128f)
                close()
            }
        }.build()
        return _Twenty!!
    }

@Suppress("ObjectPropertyName")
private var _Twenty: ImageVector? = null
