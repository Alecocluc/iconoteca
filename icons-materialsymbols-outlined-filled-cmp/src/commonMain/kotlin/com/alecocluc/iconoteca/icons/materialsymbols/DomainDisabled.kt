package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DomainDisabled: ImageVector
    get() {
        if (_DomainDisabled != null) {
            return _DomainDisabled!!
        }
        _DomainDisabled = ImageVector.Builder(
            name = "DomainDisabled",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(880f, 809f)
                lineTo(820f, 749f)
                lineTo(820f, 345f)
                lineTo(416f, 345f)
                lineTo(410f, 340f)
                lineTo(410f, 180f)
                lineTo(252f, 180f)
                lineTo(192f, 120f)
                lineTo(470f, 120f)
                lineTo(470f, 285f)
                lineTo(880f, 285f)
                lineTo(880f, 809f)
                close()
                moveTo(834f, 932f)
                lineTo(742f, 840f)
                lineTo(80f, 840f)
                lineTo(80f, 179f)
                lineTo(28f, 127f)
                lineTo(70f, 84f)
                lineTo(876f, 890f)
                lineTo(834f, 932f)
                close()
                moveTo(140f, 780f)
                lineTo(245f, 780f)
                lineTo(245f, 675f)
                lineTo(140f, 675f)
                lineTo(140f, 780f)
                close()
                moveTo(140f, 615f)
                lineTo(245f, 615f)
                lineTo(245f, 510f)
                lineTo(140f, 510f)
                lineTo(140f, 615f)
                close()
                moveTo(140f, 450f)
                lineTo(245f, 450f)
                lineTo(245f, 345f)
                lineTo(140f, 345f)
                lineTo(140f, 450f)
                close()
                moveTo(305f, 780f)
                lineTo(410f, 780f)
                lineTo(410f, 675f)
                lineTo(305f, 675f)
                lineTo(305f, 780f)
                close()
                moveTo(305f, 615f)
                lineTo(410f, 615f)
                lineTo(410f, 510f)
                lineTo(305f, 510f)
                lineTo(305f, 615f)
                close()
                moveTo(470f, 780f)
                lineTo(681f, 780f)
                lineTo(576f, 675f)
                lineTo(470f, 675f)
                lineTo(470f, 780f)
                close()
                moveTo(715f, 510f)
                lineTo(655f, 510f)
                lineTo(655f, 450f)
                lineTo(715f, 450f)
                lineTo(715f, 510f)
                close()
            }
        }.build()
        return _DomainDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _DomainDisabled: ImageVector? = null
