package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.TidalLogo: ImageVector
    get() {
        if (_TidalLogo != null) {
            return _TidalLogo!!
        }
        _TidalLogo = ImageVector.Builder(
            name = "TidalLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(252.49f, 87.51f)
                lineToRelative(-38f, -38f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineTo(168f, 79f)
                lineTo(136.49f, 47.51f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineTo(88f, 79f)
                lineTo(58.49f, 49.51f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineToRelative(-38f, 38f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 17f)
                lineToRelative(38f, 38f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 0f)
                lineTo(88f, 113f)
                lineToRelative(23f, 23f)
                lineTo(79.51f, 167.51f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 17f)
                lineToRelative(40f, 40f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 0f)
                lineToRelative(40f, -40f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -17f)
                lineTo(145f, 136f)
                lineToRelative(23f, -23f)
                lineToRelative(29.51f, 29.52f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 0f)
                lineToRelative(38f, -38f)
                arcTo(12f, 12f, 0f, false, false, 252.49f, 87.51f)
                close()
                moveTo(50f, 117f)
                lineTo(29f, 96f)
                lineTo(50f, 75f)
                lineTo(71f, 96f)
                close()
                moveToRelative(78f, 82f)
                lineToRelative(-23f, -23f)
                lineToRelative(23f, -23f)
                lineToRelative(23f, 23f)
                close()
                moveToRelative(0f, -80f)
                lineTo(105f, 96f)
                lineToRelative(23f, -23f)
                lineToRelative(23f, 23f)
                close()
                moveToRelative(78f, -2f)
                lineTo(185f, 96f)
                lineToRelative(21f, -21f)
                lineToRelative(21f, 21f)
                close()
            }
        }.build()
        return _TidalLogo!!
    }

@Suppress("ObjectPropertyName")
private var _TidalLogo: ImageVector? = null
