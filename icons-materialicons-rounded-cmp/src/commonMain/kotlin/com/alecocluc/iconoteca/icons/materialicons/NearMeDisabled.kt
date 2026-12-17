package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.NearMeDisabled: ImageVector
    get() {
        if (_NearMeDisabled != null) {
            return _NearMeDisabled!!
        }
        _NearMeDisabled = ImageVector.Builder(
            name = "NearMeDisabled",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12f, 6.34f)
                lineToRelative(6.95f, -2.58f)
                curveToRelative(0.8f, -0.3f, 1.58f, 0.48f, 1.29f, 1.29f)
                lineTo(17.66f, 12f)
                lineTo(12f, 6.34f)
                close()
                moveToRelative(9.9f, 12.73f)
                lineTo(4.93f, 2.1f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, 1.41f)
                lineToRelative(4.36f, 4.36f)
                lineToRelative(-4.2f, 1.56f)
                curveToRelative(-0.41f, 0.16f, -0.68f, 0.54f, -0.68f, 0.97f)
                curveToRelative(0f, 0.42f, 0.26f, 0.8f, 0.65f, 0.96f)
                lineToRelative(6.42f, 2.57f)
                lineToRelative(2.57f, 6.42f)
                curveToRelative(0.16f, 0.39f, 0.54f, 0.65f, 0.96f, 0.65f)
                curveToRelative(0.43f, 0f, 0.82f, -0.27f, 0.97f, -0.67f)
                lineToRelative(1.56f, -4.2f)
                lineToRelative(4.36f, 4.36f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                curveToRelative(0.39f, -0.4f, 0.39f, -1.03f, 0f, -1.42f)
                close()
            }
        }.build()
        return _NearMeDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _NearMeDisabled: ImageVector? = null
