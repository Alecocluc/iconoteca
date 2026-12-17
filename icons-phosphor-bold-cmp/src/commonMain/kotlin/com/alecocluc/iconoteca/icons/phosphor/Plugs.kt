package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Plugs: ImageVector
    get() {
        if (_Plugs != null) {
            return _Plugs!!
        }
        _Plugs = ImageVector.Builder(
            name = "Plugs",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(137f, 168f)
                lineToRelative(11.52f, -11.51f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, -17f)
                lineTo(120f, 151f)
                lineToRelative(-15f, -15f)
                lineToRelative(11.52f, -11.51f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, -17f)
                lineTo(88f, 119f)
                lineTo(72.49f, 103.51f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 17f)
                lineTo(59f, 124f)
                lineTo(38.54f, 144.49f)
                arcToRelative(36f, 36f, 0f, false, false, 0f, 50.91f)
                lineToRelative(2.55f, 2.54f)
                lineTo(15.51f, 223.51f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 17f)
                lineToRelative(25.57f, -25.58f)
                lineToRelative(2.54f, 2.55f)
                arcToRelative(36.06f, 36.06f, 0f, false, false, 50.91f, 0f)
                lineTo(132f, 197f)
                lineToRelative(3.51f, 3.52f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, -17f)
                close()
                moveTo(94.54f, 200.49f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                lineTo(55.51f, 178.43f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -17f)
                lineTo(76f, 141f)
                lineToRelative(39f, 39f)
                close()
                moveToRelative(146f, -185f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineTo(197.94f, 41.09f)
                lineToRelative(-2.54f, -2.55f)
                arcToRelative(36.05f, 36.05f, 0f, false, false, -50.91f, 0f)
                lineTo(124f, 59f)
                lineToRelative(-3.51f, -3.52f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 17f)
                lineToRelative(80f, 80f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, -17f)
                lineTo(197f, 132f)
                lineToRelative(20.49f, -20.49f)
                arcToRelative(36f, 36f, 0f, false, false, 0f, -50.91f)
                lineToRelative(-2.55f, -2.54f)
                lineToRelative(25.58f, -25.57f)
                arcTo(12f, 12f, 0f, false, false, 240.49f, 15.51f)
                close()
                moveToRelative(-40f, 79f)
                lineTo(180f, 115f)
                lineTo(141f, 76f)
                lineToRelative(20.49f, -20.49f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 0f)
                lineToRelative(22.06f, 22.06f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 17f)
                close()
            }
        }.build()
        return _Plugs!!
    }

@Suppress("ObjectPropertyName")
private var _Plugs: ImageVector? = null
