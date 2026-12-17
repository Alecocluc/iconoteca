package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.BookOpenReader: ImageVector
    get() {
        if (_BookOpenReader != null) {
            return _BookOpenReader!!
        }
        _BookOpenReader = ImageVector.Builder(
            name = "BookOpenReader",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 152f)
                arcToRelative(88f, 88f, 0f, true, false, 0f, -176f)
                arcToRelative(88f, 88f, 0f, true, false, 0f, 176f)
                close()
                moveToRelative(0f, 298.7f)
                lineToRelative(0f, -149.3f)
                curveToRelative(16.3f, -6.8f, 32.9f, -13.7f, 49.7f, -20.7f)
                curveToRelative(39f, -16.2f, 80.8f, -24.6f, 123.1f, -24.6f)
                lineToRelative(19.2f, 0f)
                lineToRelative(0f, 160f)
                lineToRelative(-19.2f, 0f)
                curveToRelative(-59.1f, 0f, -117.7f, 11.7f, -172.3f, 34.5f)
                lineToRelative(-0.5f, 0.2f)
                close()
                moveTo(256f, 232f)
                lineToRelative(-25.1f, -10.5f)
                curveTo(184.1f, 202f, 133.9f, 192f, 83.2f, 192f)
                lineTo(48f, 192f)
                curveToRelative(-26.5f, 0f, -48f, 21.5f, -48f, 48f)
                lineTo(0f, 432f)
                curveToRelative(0f, 26.5f, 21.5f, 48f, 48f, 48f)
                lineToRelative(35.2f, 0f)
                curveToRelative(50.7f, 0f, 100.9f, 10f, 147.7f, 29.5f)
                lineToRelative(12.8f, 5.3f)
                curveToRelative(7.9f, 3.3f, 16.7f, 3.3f, 24.6f, 0f)
                lineToRelative(12.8f, -5.3f)
                curveToRelative(46.8f, -19.5f, 97f, -29.5f, 147.7f, -29.5f)
                lineToRelative(35.2f, 0f)
                curveToRelative(26.5f, 0f, 48f, -21.5f, 48f, -48f)
                lineToRelative(0f, -192f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                lineToRelative(-35.2f, 0f)
                curveToRelative(-50.7f, 0f, -100.9f, 10f, -147.7f, 29.5f)
                lineTo(256f, 232f)
                close()
            }
        }.build()
        return _BookOpenReader!!
    }

@Suppress("ObjectPropertyName")
private var _BookOpenReader: ImageVector? = null
