package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BarcodeScanner: ImageVector
    get() {
        if (_BarcodeScanner != null) {
            return _BarcodeScanner!!
        }
        _BarcodeScanner = ImageVector.Builder(
            name = "BarcodeScanner",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 840f)
                lineTo(40f, 658f)
                lineTo(100f, 658f)
                lineTo(100f, 780f)
                lineTo(222f, 780f)
                lineTo(222f, 840f)
                lineTo(40f, 840f)
                close()
                moveTo(737f, 840f)
                lineTo(737f, 780f)
                lineTo(859f, 780f)
                lineTo(859f, 658f)
                lineTo(919f, 658f)
                lineTo(919f, 840f)
                lineTo(737f, 840f)
                close()
                moveTo(153f, 729f)
                lineTo(153f, 230f)
                lineTo(233f, 230f)
                lineTo(233f, 729f)
                lineTo(153f, 729f)
                close()
                moveTo(274f, 729f)
                lineTo(274f, 230f)
                lineTo(316f, 230f)
                lineTo(316f, 729f)
                lineTo(274f, 729f)
                close()
                moveTo(396f, 729f)
                lineTo(396f, 230f)
                lineTo(479f, 230f)
                lineTo(479f, 729f)
                lineTo(396f, 729f)
                close()
                moveTo(521f, 729f)
                lineTo(521f, 230f)
                lineTo(642f, 230f)
                lineTo(642f, 729f)
                lineTo(521f, 729f)
                close()
                moveTo(684f, 729f)
                lineTo(684f, 230f)
                lineTo(726f, 230f)
                lineTo(726f, 729f)
                lineTo(684f, 729f)
                close()
                moveTo(767f, 729f)
                lineTo(767f, 230f)
                lineTo(805f, 230f)
                lineTo(805f, 729f)
                lineTo(767f, 729f)
                close()
                moveTo(40f, 302f)
                lineTo(40f, 120f)
                lineTo(222f, 120f)
                lineTo(222f, 180f)
                lineTo(100f, 180f)
                lineTo(100f, 302f)
                lineTo(40f, 302f)
                close()
                moveTo(859f, 302f)
                lineTo(859f, 180f)
                lineTo(737f, 180f)
                lineTo(737f, 120f)
                lineTo(919f, 120f)
                lineTo(919f, 302f)
                lineTo(859f, 302f)
                close()
            }
        }.build()
        return _BarcodeScanner!!
    }

@Suppress("ObjectPropertyName")
private var _BarcodeScanner: ImageVector? = null
