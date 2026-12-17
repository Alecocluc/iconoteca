package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.BookBible: ImageVector
    get() {
        if (_BookBible != null) {
            return _BookBible!!
        }
        _BookBible = ImageVector.Builder(
            name = "BookBible",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96f, 512f)
                curveToRelative(-53f, 0f, -96f, -43f, -96f, -96f)
                lineTo(0f, 96f)
                curveTo(0f, 43f, 43f, 0f, 96f, 0f)
                lineTo(400f, 0f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                lineToRelative(0f, 288f)
                curveToRelative(0f, 20.9f, -13.4f, 38.7f, -32f, 45.3f)
                lineToRelative(0f, 66.7f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineTo(96f, 512f)
                close()
                moveToRelative(0f, -128f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(256f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(-256f, 0f)
                close()
                moveTo(192f, 80f)
                lineToRelative(0f, 48f)
                lineToRelative(-48f, 0f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(48f, 0f)
                lineToRelative(0f, 112f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(32f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -112f)
                lineToRelative(48f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                lineToRelative(-48f, 0f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                lineToRelative(-32f, 0f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                close()
            }
        }.build()
        return _BookBible!!
    }

@Suppress("ObjectPropertyName")
private var _BookBible: ImageVector? = null
