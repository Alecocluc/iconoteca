package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Vault: ImageVector
    get() {
        if (_Vault != null) {
            return _Vault!!
        }
        _Vault = ImageVector.Builder(
            name = "Vault",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 32f)
                curveTo(28.7f, 32f, 0f, 60.7f, 0f, 96f)
                lineTo(0f, 416f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(256f, 0f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -320f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 32f)
                close()
                moveTo(256f, 256f)
                arcToRelative(64f, 64f, 0f, true, false, -128f, 0f)
                arcToRelative(64f, 64f, 0f, true, false, 128f, 0f)
                close()
                moveTo(64f, 256f)
                arcToRelative(128f, 128f, 0f, true, true, 256f, 0f)
                arcToRelative(128f, 128f, 0f, true, true, -256f, 0f)
                close()
                moveToRelative(384f, -48f)
                curveToRelative(0f, 17.8f, -9.7f, 33.3f, -24f, 41.6f)
                lineToRelative(0f, 78.4f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -78.4f)
                curveToRelative(-14.3f, -8.3f, -24f, -23.8f, -24f, -41.6f)
                curveToRelative(0f, -26.5f, 21.5f, -48f, 48f, -48f)
                reflectiveCurveToRelative(48f, 21.5f, 48f, 48f)
                close()
            }
        }.build()
        return _Vault!!
    }

@Suppress("ObjectPropertyName")
private var _Vault: ImageVector? = null
