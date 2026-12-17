package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Wrench: ImageVector
    get() {
        if (_Wrench != null) {
            return _Wrench!!
        }
        _Wrench = ImageVector.Builder(
            name = "Wrench",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(223.05f, 70.5f)
                arcToRelative(4f, 4f, 0f, false, false, -6.42f, -1.44f)
                lineToRelative(-41.82f, 38.6f)
                lineTo(153f, 103f)
                lineToRelative(-4.68f, -21.79f)
                lineToRelative(38.6f, -41.82f)
                arcToRelative(4f, 4f, 0f, false, false, -1.44f, -6.43f)
                arcTo(68f, 68f, 0f, false, false, 98.94f, 126f)
                lineTo(36.4f, 180f)
                lineToRelative(-0.21f, 0.2f)
                arcToRelative(28f, 28f, 0f, false, false, 39.6f, 39.6f)
                lineToRelative(0.2f, -0.21f)
                lineToRelative(54f, -62.54f)
                arcTo(68f, 68f, 0f, false, false, 228f, 96f)
                arcTo(67.51f, 67.51f, 0f, false, false, 223.05f, 70.5f)
                close()
                moveTo(160f, 156f)
                arcToRelative(60f, 60f, 0f, false, true, -29f, -7.47f)
                arcToRelative(4f, 4f, 0f, false, false, -5f, 0.89f)
                lineTo(70f, 214.25f)
                arcTo(20f, 20f, 0f, false, true, 41.75f, 186f)
                lineToRelative(64.82f, -56f)
                arcToRelative(4f, 4f, 0f, false, false, 0.89f, -5f)
                arcToRelative(60f, 60f, 0f, false, true, 69.46f, -86.59f)
                lineTo(141.05f, 77.29f)
                arcToRelative(4f, 4f, 0f, false, false, -1f, 3.55f)
                lineToRelative(5.66f, 26.35f)
                arcToRelative(4f, 4f, 0f, false, false, 3.07f, 3.07f)
                lineToRelative(26.35f, 5.66f)
                arcToRelative(4f, 4f, 0f, false, false, 3.55f, -1f)
                lineToRelative(38.87f, -35.87f)
                arcTo(60.05f, 60.05f, 0f, false, true, 160f, 156f)
                close()
            }
        }.build()
        return _Wrench!!
    }

@Suppress("ObjectPropertyName")
private var _Wrench: ImageVector? = null
