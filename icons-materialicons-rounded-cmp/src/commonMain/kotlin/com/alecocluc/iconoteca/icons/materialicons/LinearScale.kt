package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.LinearScale: ImageVector
    get() {
        if (_LinearScale != null) {
            return _LinearScale!!
        }
        _LinearScale = ImageVector.Builder(
            name = "LinearScale",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 7f)
                curveToRelative(-2.41f, 0f, -4.43f, 1.72f, -4.9f, 4f)
                horizontalLineTo(6.79f)
                curveToRelative(-0.39f, -0.88f, -1.27f, -1.5f, -2.29f, -1.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                curveToRelative(1.02f, 0f, 1.9f, -0.62f, 2.29f, -1.5f)
                horizontalLineToRelative(5.31f)
                arcTo(5f, 5f, 0f, true, false, 17f, 7f)
                close()
                moveToRelative(0f, 8f)
                curveToRelative(-1.65f, 0f, -3f, -1.35f, -3f, -3f)
                reflectiveCurveToRelative(1.35f, -3f, 3f, -3f)
                reflectiveCurveToRelative(3f, 1.35f, 3f, 3f)
                reflectiveCurveToRelative(-1.35f, 3f, -3f, 3f)
                close()
            }
        }.build()
        return _LinearScale!!
    }

@Suppress("ObjectPropertyName")
private var _LinearScale: ImageVector? = null
