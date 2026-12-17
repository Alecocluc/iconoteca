package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Trivago: ImageVector
    get() {
        if (_Trivago != null) {
            return _Trivago!!
        }
        _Trivago = ImageVector.Builder(
            name = "Trivago",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.8112f, 0f)
                arcToRelative(0.2537f, 0.2537f, 0f, false, false, -0.1336f, 0.0416f)
                lineTo(2.8311f, 3.1804f)
                arcToRelative(0.4265f, 0.4265f, 0f, false, false, -0.1947f, 0.3579f)
                verticalLineToRelative(9.285f)
                curveToRelative(0f, 0.141f, 0.1144f, 0.2554f, 0.2555f, 0.2554f)
                horizontalLineToRelative(5.1808f)
                lineToRelative(10.358f, -5.7274f)
                arcToRelative(0.4263f, 0.4263f, 0f, false, false, 0.22f, -0.3732f)
                verticalLineTo(1.6774f)
                curveToRelative(0f, -0.1949f, -0.2092f, -0.3182f, -0.3797f, -0.2239f)
                lineTo(8.0727f, 7.0923f)
                verticalLineTo(0.2563f)
                curveToRelative(0f, -0.1521f, -0.1265f, -0.2589f, -0.2615f, -0.2563f)
                close()
                moveToRelative(0.0172f, 14.7072f)
                lineToRelative(-4.9307f, 0.0002f)
                curveToRelative(-0.1457f, 0f, -0.2607f, 0.1216f, -0.2555f, 0.2672f)
                curveTo(2.822f, 19.9896f, 6.9445f, 24f, 12.0032f, 24f)
                curveToRelative(5.059f, 0f, 9.18f, -4.01f, 9.3602f, -9.0246f)
                curveToRelative(0.0053f, -0.1461f, -0.1102f, -0.2682f, -0.2564f, -0.2682f)
                horizontalLineToRelative(-4.9319f)
                curveToRelative(-0.1312f, 0f, -0.2442f, 0.1073f, -0.2545f, 0.238f)
                curveToRelative(-0.1592f, 2.025f, -1.8517f, 3.6185f, -3.9173f, 3.6185f)
                curveToRelative(-2.4784f, 0f, -3.4806f, -2.1046f, -3.4808f, -2.105f)
                curveToRelative(-0.3197f, -0.6025f, -0.4129f, -1.1898f, -0.4394f, -1.5183f)
                arcToRelative(0.255f, 0.255f, 0f, false, false, -0.2547f, -0.2332f)
                close()
            }
        }.build()
        return _Trivago!!
    }

@Suppress("ObjectPropertyName")
private var _Trivago: ImageVector? = null
