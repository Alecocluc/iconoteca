package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.EncryptedAddCircle: ImageVector
    get() {
        if (_EncryptedAddCircle != null) {
            return _EncryptedAddCircle!!
        }
        _EncryptedAddCircle = ImageVector.Builder(
            name = "EncryptedAddCircle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 438f)
                lineTo(160f, 199f)
                lineTo(480f, 79f)
                lineTo(800f, 199f)
                lineTo(800f, 444f)
                lineTo(740f, 444f)
                lineTo(740f, 241f)
                lineTo(480f, 145f)
                lineTo(220f, 241f)
                lineTo(220f, 438f)
                quadTo(220f, 507f, 240f, 565.5f)
                quadTo(260f, 624f, 292.5f, 670.5f)
                quadTo(325f, 717f, 365.5f, 750.5f)
                quadTo(406f, 784f, 446f, 802.95f)
                lineTo(446f, 870f)
                quadTo(321f, 827f, 240.5f, 708f)
                quadTo(160f, 589f, 160f, 438f)
                close()
                moveTo(480f, 481f)
                close()
                moveTo(678f, 800f)
                lineTo(711f, 800f)
                lineTo(711f, 710f)
                lineTo(801f, 710f)
                lineTo(801f, 677f)
                lineTo(711f, 677f)
                lineTo(711f, 587f)
                lineTo(678f, 587f)
                lineTo(678f, 677f)
                lineTo(588f, 677f)
                lineTo(588f, 710f)
                lineTo(678f, 710f)
                lineTo(678f, 800f)
                close()
                moveTo(692.5f, 880f)
                quadTo(615f, 880f, 560f, 824.5f)
                quadTo(505f, 769f, 505f, 693f)
                quadTo(505f, 614.57f, 559.99f, 559.28f)
                quadTo(614.98f, 504f, 693f, 504f)
                quadTo(770f, 504f, 825.5f, 559.28f)
                quadTo(881f, 614.57f, 881f, 693f)
                quadTo(881f, 769f, 825.5f, 824.5f)
                quadTo(770f, 880f, 692.5f, 880f)
                close()
                moveTo(529.5f, 440.2f)
                quadTo(550f, 419.41f, 550f, 390.2f)
                quadTo(550f, 361f, 529.41f, 340.5f)
                quadTo(508.82f, 320f, 479.91f, 320f)
                quadTo(451f, 320f, 430f, 340.59f)
                quadTo(409f, 361.18f, 409f, 390.09f)
                quadTo(409f, 419f, 429.8f, 440f)
                quadTo(450.59f, 461f, 479.8f, 461f)
                quadTo(509f, 461f, 529.5f, 440.2f)
                close()
            }
        }.build()
        return _EncryptedAddCircle!!
    }

@Suppress("ObjectPropertyName")
private var _EncryptedAddCircle: ImageVector? = null
