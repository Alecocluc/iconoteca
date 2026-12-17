package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.User: ImageVector
    get() {
        if (_User != null) {
            return _User!!
        }
        _User = ImageVector.Builder(
            name = "User",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(234.38f, 210f)
                arcToRelative(123.36f, 123.36f, 0f, false, false, -60.78f, -53.23f)
                arcToRelative(76f, 76f, 0f, true, false, -91.2f, 0f)
                arcTo(123.36f, 123.36f, 0f, false, false, 21.62f, 210f)
                arcToRelative(12f, 12f, 0f, true, false, 20.77f, 12f)
                curveToRelative(18.12f, -31.32f, 50.12f, -50f, 85.61f, -50f)
                reflectiveCurveToRelative(67.49f, 18.69f, 85.61f, 50f)
                arcToRelative(12f, 12f, 0f, false, false, 20.77f, -12f)
                close()
                moveTo(76f, 96f)
                arcToRelative(52f, 52f, 0f, true, true, 52f, 52f)
                arcTo(52.06f, 52.06f, 0f, false, true, 76f, 96f)
                close()
            }
        }.build()
        return _User!!
    }

@Suppress("ObjectPropertyName")
private var _User: ImageVector? = null
