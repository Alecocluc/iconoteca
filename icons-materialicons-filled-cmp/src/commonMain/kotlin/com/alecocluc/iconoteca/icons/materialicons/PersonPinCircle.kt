package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.PersonPinCircle: ImageVector
    get() {
        if (_PersonPinCircle != null) {
            return _PersonPinCircle!!
        }
        _PersonPinCircle = ImageVector.Builder(
            name = "PersonPinCircle",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveTo(8.14f, 2f, 5f, 5.14f, 5f, 9f)
                curveToRelative(0f, 5.25f, 7f, 13f, 7f, 13f)
                reflectiveCurveToRelative(7f, -7.75f, 7f, -13f)
                curveToRelative(0f, -3.86f, -3.14f, -7f, -7f, -7f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(2f, 2f, 0f, true, true, 0.001f, 4.001f)
                arcTo(2f, 2f, 0f, false, true, 12f, 4f)
                close()
                moveToRelative(0f, 10f)
                curveToRelative(-1.67f, 0f, -3.14f, -0.85f, -4f, -2.15f)
                curveToRelative(0.02f, -1.32f, 2.67f, -2.05f, 4f, -2.05f)
                reflectiveCurveToRelative(3.98f, 0.73f, 4f, 2.05f)
                arcTo(4.783f, 4.783f, 0f, false, true, 12f, 14f)
                close()
            }
        }.build()
        return _PersonPinCircle!!
    }

@Suppress("ObjectPropertyName")
private var _PersonPinCircle: ImageVector? = null
