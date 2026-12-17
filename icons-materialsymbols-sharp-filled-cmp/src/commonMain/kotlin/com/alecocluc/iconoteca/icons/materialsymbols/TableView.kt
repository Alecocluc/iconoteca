package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.TableView: ImageVector
    get() {
        if (_TableView != null) {
            return _TableView!!
        }
        _TableView = ImageVector.Builder(
            name = "TableView",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 880f)
                lineTo(530f, 880f)
                lineTo(530f, 702f)
                lineTo(240f, 702f)
                lineTo(240f, 880f)
                close()
                moveTo(590f, 880f)
                lineTo(880f, 880f)
                lineTo(880f, 702f)
                lineTo(590f, 702f)
                lineTo(590f, 880f)
                close()
                moveTo(80f, 716f)
                lineTo(80f, 80f)
                lineTo(716f, 80f)
                lineTo(716f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 716f)
                lineTo(80f, 716f)
                close()
                moveTo(240f, 642f)
                lineTo(530f, 642f)
                lineTo(530f, 464f)
                lineTo(240f, 464f)
                lineTo(240f, 642f)
                close()
                moveTo(590f, 642f)
                lineTo(880f, 642f)
                lineTo(880f, 464f)
                lineTo(590f, 464f)
                lineTo(590f, 642f)
                close()
                moveTo(240f, 404f)
                lineTo(880f, 404f)
                lineTo(880f, 240f)
                lineTo(240f, 240f)
                lineTo(240f, 404f)
                close()
            }
        }.build()
        return _TableView!!
    }

@Suppress("ObjectPropertyName")
private var _TableView: ImageVector? = null
