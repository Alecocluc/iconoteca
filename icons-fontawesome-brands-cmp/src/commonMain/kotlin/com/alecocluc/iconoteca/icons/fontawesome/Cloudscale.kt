package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Cloudscale: ImageVector
    get() {
        if (_Cloudscale != null) {
            return _Cloudscale!!
        }
        _Cloudscale = ImageVector.Builder(
            name = "Cloudscale",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(318.1f, 154f)
                lineToRelative(-9.4f, 7.6f)
                curveToRelative(-22.5f, -19.3f, -51.5f, -33.6f, -83.3f, -33.6f)
                curveToRelative(-71.6f, 0f, -129.4f, 60.8f, -129.4f, 132.3f)
                curveToRelative(0f, 6.6f, 0.4f, 13.1f, 1.4f, 19.4f)
                curveToRelative(-2f, -56f, 41.8f, -97.4f, 92.6f, -97.4f)
                curveToRelative(24.2f, 0f, 46.2f, 9.4f, 62.6f, 24.7f)
                lineToRelative(-25.2f, 20.4f)
                curveToRelative(-8.3f, -0.9f, -16.8f, 1.8f, -23.1f, 8.1f)
                curveToRelative(-11.1f, 11f, -11.1f, 28.9f, 0f, 40f)
                curveToRelative(11.1f, 11f, 28.9f, 11f, 40f, 0f)
                curveToRelative(6.3f, -6.3f, 9f, -14.9f, 8.1f, -23.1f)
                lineToRelative(75.2f, -88.8f)
                curveToRelative(6.3f, -6.5f, -3.3f, -15.9f, -9.5f, -9.6f)
                close()
                moveTo(213.7f, 246.5f)
                arcToRelative(14f, 14f, 0f, true, true, 20.6f, 19f)
                arcToRelative(14f, 14f, 0f, true, true, -20.6f, -19f)
                close()
                moveTo(224f, 32f)
                arcToRelative(224f, 224f, 0f, true, false, 0f, 448f)
                arcToRelative(224f, 224f, 0f, true, false, 0f, -448f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(160f, 160f, 0f, true, true, 0f, 320f)
                arcToRelative(160f, 160f, 0f, true, true, 0f, -320f)
                close()
            }
        }.build()
        return _Cloudscale!!
    }

@Suppress("ObjectPropertyName")
private var _Cloudscale: ImageVector? = null
