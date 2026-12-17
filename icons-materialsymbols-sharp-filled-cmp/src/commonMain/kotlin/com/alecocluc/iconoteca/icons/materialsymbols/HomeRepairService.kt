package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.HomeRepairService: ImageVector
    get() {
        if (_HomeRepairService != null) {
            return _HomeRepairService!!
        }
        _HomeRepairService = ImageVector.Builder(
            name = "HomeRepairService",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(340f, 320f)
                lineTo(620f, 320f)
                lineTo(620f, 220f)
                lineTo(340f, 220f)
                lineTo(340f, 320f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 590f)
                lineTo(240f, 590f)
                lineTo(240f, 650f)
                lineTo(300f, 650f)
                lineTo(300f, 590f)
                lineTo(660f, 590f)
                lineTo(660f, 650f)
                lineTo(720f, 650f)
                lineTo(720f, 590f)
                lineTo(880f, 590f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(80f, 530f)
                lineTo(80f, 320f)
                lineTo(280f, 320f)
                lineTo(280f, 160f)
                lineTo(680f, 160f)
                lineTo(680f, 320f)
                lineTo(880f, 320f)
                lineTo(880f, 530f)
                lineTo(720f, 530f)
                lineTo(720f, 470f)
                lineTo(660f, 470f)
                lineTo(660f, 530f)
                lineTo(300f, 530f)
                lineTo(300f, 470f)
                lineTo(240f, 470f)
                lineTo(240f, 530f)
                lineTo(80f, 530f)
                close()
            }
        }.build()
        return _HomeRepairService!!
    }

@Suppress("ObjectPropertyName")
private var _HomeRepairService: ImageVector? = null
