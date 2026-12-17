package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.TestTube: ImageVector
    get() {
        if (_TestTube != null) {
            return _TestTube!!
        }
        _TestTube = ImageVector.Builder(
            name = "TestTube",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240.49f, 83.51f)
                lineToRelative(-60f, -60f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineTo(34.28f, 152.75f)
                arcToRelative(48.77f, 48.77f, 0f, false, false, 69f, 69f)
                lineTo(214.48f, 110.49f)
                lineToRelative(21.31f, -7.11f)
                arcToRelative(12f, 12f, 0f, false, false, 4.7f, -19.87f)
                close()
                moveTo(86.28f, 204.75f)
                arcToRelative(24.77f, 24.77f, 0f, false, true, -35f, -35f)
                lineToRelative(28.13f, -28.13f)
                curveToRelative(7.73f, -2.41f, 19.58f, -3f, 35.06f, 5f)
                arcToRelative(83.94f, 83.94f, 0f, false, false, 21.95f, 8f)
                close()
                moveTo(204.2f, 88.62f)
                arcToRelative(12.15f, 12.15f, 0f, false, false, -4.69f, 2.89f)
                lineToRelative(-38.89f, 38.9f)
                curveToRelative(-7.73f, 2.41f, -19.58f, 3f, -35.06f, -5f)
                arcToRelative(83.94f, 83.94f, 0f, false, false, -21.94f, -8f)
                lineTo(172f, 49f)
                lineToRelative(37.79f, 37.79f)
                close()
            }
        }.build()
        return _TestTube!!
    }

@Suppress("ObjectPropertyName")
private var _TestTube: ImageVector? = null
