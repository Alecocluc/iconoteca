package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.BookOpen: ImageVector
    get() {
        if (_BookOpen != null) {
            return _BookOpen!!
        }
        _BookOpen = ImageVector.Builder(
            name = "BookOpen",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 141.3f)
                lineToRelative(0f, 309.3f)
                lineToRelative(0.5f, -0.2f)
                curveTo(311.1f, 427.7f, 369.7f, 416f, 428.8f, 416f)
                lineToRelative(19.2f, 0f)
                lineToRelative(0f, -320f)
                lineToRelative(-19.2f, 0f)
                curveToRelative(-42.2f, 0f, -84.1f, 8.4f, -123.1f, 24.6f)
                curveToRelative(-16.8f, 7f, -33.4f, 13.9f, -49.7f, 20.7f)
                close()
                moveTo(230.9f, 61.5f)
                lineTo(256f, 72f)
                lineTo(281.1f, 61.5f)
                curveTo(327.9f, 42f, 378.1f, 32f, 428.8f, 32f)
                lineTo(464f, 32f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                lineToRelative(0f, 352f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineToRelative(-35.2f, 0f)
                curveToRelative(-50.7f, 0f, -100.9f, 10f, -147.7f, 29.5f)
                lineToRelative(-12.8f, 5.3f)
                curveToRelative(-7.9f, 3.3f, -16.7f, 3.3f, -24.6f, 0f)
                lineToRelative(-12.8f, -5.3f)
                curveTo(184.1f, 490f, 133.9f, 480f, 83.2f, 480f)
                lineTo(48f, 480f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineTo(0f, 80f)
                curveTo(0f, 53.5f, 21.5f, 32f, 48f, 32f)
                lineToRelative(35.2f, 0f)
                curveToRelative(50.7f, 0f, 100.9f, 10f, 147.7f, 29.5f)
                close()
            }
        }.build()
        return _BookOpen!!
    }

@Suppress("ObjectPropertyName")
private var _BookOpen: ImageVector? = null
