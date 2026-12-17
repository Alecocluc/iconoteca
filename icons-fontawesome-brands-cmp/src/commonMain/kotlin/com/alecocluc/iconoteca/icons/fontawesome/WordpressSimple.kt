package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.WordpressSimple: ImageVector
    get() {
        if (_WordpressSimple != null) {
            return _WordpressSimple!!
        }
        _WordpressSimple = ImageVector.Builder(
            name = "WordpressSimple",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 8f)
                arcToRelative(248f, 248f, 0f, true, false, 0f, 496f)
                arcToRelative(248f, 248f, 0f, true, false, 0f, -496f)
                close()
                moveTo(33f, 256f)
                curveToRelative(0f, -32.3f, 6.9f, -63f, 19.3f, -90.7f)
                lineTo(158.7f, 456.7f)
                curveTo(84.3f, 420.5f, 33f, 344.2f, 33f, 256f)
                close()
                moveTo(256f, 479f)
                curveToRelative(-21.9f, 0f, -43f, -3.2f, -63f, -9.1f)
                lineToRelative(66.9f, -194.4f)
                lineToRelative(68.5f, 187.8f)
                curveToRelative(0.5f, 1.1f, 1f, 2.1f, 1.6f, 3.1f)
                curveToRelative(-23.1f, 8.1f, -48f, 12.6f, -74f, 12.6f)
                close()
                moveToRelative(30.7f, -327.5f)
                curveToRelative(13.4f, -0.7f, 25.5f, -2.1f, 25.5f, -2.1f)
                curveToRelative(12f, -1.4f, 10.6f, -19.1f, -1.4f, -18.4f)
                curveToRelative(0f, 0f, -36.1f, 2.8f, -59.4f, 2.8f)
                curveToRelative(-21.9f, 0f, -58.7f, -2.8f, -58.7f, -2.8f)
                curveToRelative(-12f, -0.7f, -13.4f, 17.7f, -1.4f, 18.4f)
                curveToRelative(0f, 0f, 11.4f, 1.4f, 23.4f, 2.1f)
                lineToRelative(34.7f, 95.2f)
                lineToRelative(-48.8f, 146.3f)
                lineToRelative(-81.2f, -241.5f)
                curveToRelative(13.4f, -0.7f, 25.5f, -2.1f, 25.5f, -2.1f)
                curveToRelative(12f, -1.4f, 10.6f, -19.1f, -1.4f, -18.4f)
                curveToRelative(0f, 0f, -36.1f, 2.8f, -59.4f, 2.8f)
                curveToRelative(-4.2f, 0f, -9.1f, -0.1f, -14.4f, -0.3f)
                curveToRelative(39.9f, -60.5f, 108.4f, -100.5f, 186.3f, -100.5f)
                curveToRelative(58f, 0f, 110.9f, 22.2f, 150.6f, 58.5f)
                curveToRelative(-1f, -0.1f, -1.9f, -0.2f, -2.9f, -0.2f)
                curveToRelative(-21.9f, 0f, -37.4f, 19.1f, -37.4f, 39.6f)
                curveToRelative(0f, 18.4f, 10.6f, 33.9f, 21.9f, 52.3f)
                curveToRelative(8.5f, 14.8f, 18.4f, 33.9f, 18.4f, 61.5f)
                curveToRelative(0f, 19.1f, -7.3f, 41.2f, -17f, 72.1f)
                lineToRelative(-22.2f, 74.3f)
                lineToRelative(-80.7f, -239.6f)
                close()
                moveToRelative(81.4f, 297.2f)
                lineToRelative(68.1f, -196.9f)
                curveToRelative(12.7f, -31.8f, 17f, -57.2f, 17f, -79.9f)
                curveToRelative(0f, -8.2f, -0.5f, -15.8f, -1.5f, -22.9f)
                curveToRelative(17.4f, 31.8f, 27.3f, 68.2f, 27.3f, 107f)
                curveToRelative(0f, 82.3f, -44.6f, 154.1f, -110.9f, 192.7f)
                close()
            }
        }.build()
        return _WordpressSimple!!
    }

@Suppress("ObjectPropertyName")
private var _WordpressSimple: ImageVector? = null
