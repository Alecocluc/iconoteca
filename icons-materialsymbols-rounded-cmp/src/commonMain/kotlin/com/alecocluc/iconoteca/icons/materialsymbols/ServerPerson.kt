package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ServerPerson: ImageVector
    get() {
        if (_ServerPerson != null) {
            return _ServerPerson!!
        }
        _ServerPerson = ImageVector.Builder(
            name = "ServerPerson",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(740f, 80f)
                quadTo(764f, 80f, 782f, 98f)
                quadTo(800f, 116f, 800f, 140f)
                lineTo(800f, 820f)
                quadTo(800f, 844f, 782f, 862f)
                quadTo(764f, 880f, 740f, 880f)
                lineTo(648f, 880f)
                quadTo(630.51f, 880f, 616.44f, 871f)
                quadTo(602.37f, 862f, 594f, 847f)
                lineTo(570f, 798f)
                lineTo(390f, 798f)
                lineTo(365f, 847f)
                quadTo(356.63f, 862f, 342.56f, 871f)
                quadTo(328.49f, 880f, 311f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(220f, 820f)
                lineTo(311f, 820f)
                lineTo(336f, 771f)
                quadTo(344.37f, 756f, 358.44f, 747f)
                quadTo(372.51f, 738f, 390f, 738f)
                lineTo(570f, 738f)
                quadTo(587.49f, 738f, 601.56f, 747f)
                quadTo(615.63f, 756f, 624f, 771f)
                lineTo(647.73f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                close()
                moveTo(339f, 599f)
                lineTo(621f, 599f)
                quadTo(628.77f, 599f, 634.39f, 593.39f)
                quadTo(640f, 587.77f, 640f, 580f)
                quadTo(640f, 529f, 589.5f, 510.5f)
                quadTo(539f, 492f, 480f, 492f)
                quadTo(421f, 492f, 370.5f, 510.5f)
                quadTo(320f, 529f, 320f, 580f)
                quadTo(320f, 587.77f, 325.61f, 593.39f)
                quadTo(331.23f, 599f, 339f, 599f)
                close()
                moveTo(531.5f, 403.58f)
                quadTo(553f, 382.16f, 553f, 352.08f)
                quadTo(553f, 322f, 531.58f, 300.5f)
                quadTo(510.16f, 279f, 480.08f, 279f)
                quadTo(450f, 279f, 428.5f, 300.42f)
                quadTo(407f, 321.84f, 407f, 351.92f)
                quadTo(407f, 382f, 428.42f, 403.5f)
                quadTo(449.84f, 425f, 479.92f, 425f)
                quadTo(510f, 425f, 531.5f, 403.58f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _ServerPerson!!
    }

@Suppress("ObjectPropertyName")
private var _ServerPerson: ImageVector? = null
