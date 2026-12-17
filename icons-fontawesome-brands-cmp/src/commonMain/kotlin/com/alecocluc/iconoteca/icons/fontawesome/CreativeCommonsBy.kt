package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.CreativeCommonsBy: ImageVector
    get() {
        if (_CreativeCommonsBy != null) {
            return _CreativeCommonsBy!!
        }
        _CreativeCommonsBy = ImageVector.Builder(
            name = "CreativeCommonsBy",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(322.9f, 194.4f)
                lineToRelative(0f, 101.4f)
                lineToRelative(-28.3f, 0f)
                lineToRelative(0f, 120.5f)
                lineToRelative(-77.1f, 0f)
                lineToRelative(0f, -120.4f)
                lineToRelative(-28.3f, 0f)
                lineToRelative(0f, -101.5f)
                curveToRelative(0f, -4.4f, 1.6f, -8.2f, 4.6f, -11.3f)
                curveToRelative(3.1f, -3.1f, 6.9f, -4.7f, 11.3f, -4.7f)
                lineToRelative(101.9f, 0f)
                curveToRelative(4.1f, 0f, 7.8f, 1.6f, 11.1f, 4.7f)
                curveToRelative(3.1f, 3.2f, 4.8f, 6.9f, 4.8f, 11.3f)
                close()
                moveToRelative(-32.5f, -64.5f)
                arcToRelative(34.5f, 34.5f, 0f, true, true, -69f, 0.8f)
                arcToRelative(34.5f, 34.5f, 0f, true, true, 69f, -0.8f)
                close()
                moveTo(255.6f, 8f)
                curveTo(397.4f, 8f, 504f, 118.1f, 504f, 256f)
                curveTo(504f, 403.1f, 385.5f, 504f, 255.6f, 504f)
                curveTo(121.6f, 504f, 8f, 394.5f, 8f, 256f)
                curveTo(8f, 123.1f, 112.7f, 8f, 255.6f, 8f)
                close()
                moveToRelative(0.8f, 44.7f)
                curveToRelative(-118.2f, 0f, -203.7f, 97.9f, -203.7f, 203.3f)
                curveToRelative(0f, 109.8f, 91.2f, 202.8f, 203.7f, 202.8f)
                curveToRelative(103.2f, 0f, 202.8f, -81.1f, 202.8f, -202.8f)
                curveToRelative(0.1f, -113.8f, -90.2f, -203.3f, -202.8f, -203.3f)
                close()
            }
        }.build()
        return _CreativeCommonsBy!!
    }

@Suppress("ObjectPropertyName")
private var _CreativeCommonsBy: ImageVector? = null
