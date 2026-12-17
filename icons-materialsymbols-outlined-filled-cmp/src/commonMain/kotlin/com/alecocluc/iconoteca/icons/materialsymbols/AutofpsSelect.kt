package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AutofpsSelect: ImageVector
    get() {
        if (_AutofpsSelect != null) {
            return _AutofpsSelect!!
        }
        _AutofpsSelect = ImageVector.Builder(
            name = "AutofpsSelect",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(434f, 359f)
                lineTo(477f, 242f)
                lineTo(483f, 242f)
                lineTo(527f, 359f)
                lineTo(434f, 359f)
                close()
                moveTo(480f, 578f)
                quadTo(383f, 578f, 317f, 512f)
                quadTo(251f, 446f, 251f, 349f)
                quadTo(251f, 252f, 317f, 186f)
                quadTo(383f, 120f, 480f, 120f)
                quadTo(577f, 120f, 643f, 186f)
                quadTo(709f, 252f, 709f, 349f)
                quadTo(709f, 446f, 643f, 512f)
                quadTo(577f, 578f, 480f, 578f)
                close()
                moveTo(352f, 466f)
                lineTo(395f, 466f)
                lineTo(422f, 393f)
                lineTo(538f, 393f)
                lineTo(565f, 466f)
                lineTo(608f, 466f)
                lineTo(500f, 188f)
                lineTo(460f, 188f)
                lineTo(352f, 466f)
                close()
                moveTo(120f, 880f)
                lineTo(120f, 692f)
                lineTo(180f, 692f)
                lineTo(180f, 880f)
                lineTo(120f, 880f)
                close()
                moveTo(240f, 880f)
                lineTo(240f, 692f)
                lineTo(300f, 692f)
                lineTo(300f, 880f)
                lineTo(240f, 880f)
                close()
                moveTo(360f, 880f)
                lineTo(360f, 692f)
                lineTo(420f, 692f)
                lineTo(420f, 880f)
                lineTo(360f, 880f)
                close()
                moveTo(480f, 880f)
                lineTo(480f, 692f)
                lineTo(840f, 692f)
                lineTo(840f, 880f)
                lineTo(480f, 880f)
                close()
            }
        }.build()
        return _AutofpsSelect!!
    }

@Suppress("ObjectPropertyName")
private var _AutofpsSelect: ImageVector? = null
