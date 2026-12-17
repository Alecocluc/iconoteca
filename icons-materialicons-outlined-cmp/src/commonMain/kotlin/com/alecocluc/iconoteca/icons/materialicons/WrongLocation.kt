package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.WrongLocation: ImageVector
    get() {
        if (_WrongLocation != null) {
            return _WrongLocation!!
        }
        _WrongLocation = ImageVector.Builder(
            name = "WrongLocation",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 11f)
                verticalLineToRelative(0.2f)
                curveToRelative(0f, 2.34f, -1.95f, 5.44f, -6f, 9.14f)
                curveToRelative(-4.05f, -3.7f, -6f, -6.79f, -6f, -9.14f)
                curveTo(6f, 7.57f, 8.65f, 5f, 12f, 5f)
                curveToRelative(0.34f, 0f, 0.68f, 0.03f, 1f, 0.08f)
                verticalLineTo(3.06f)
                curveToRelative(-0.33f, -0.04f, -0.66f, -0.06f, -1f, -0.06f)
                curveToRelative(-4.2f, 0f, -8f, 3.22f, -8f, 8.2f)
                curveToRelative(0f, 3.32f, 2.67f, 7.25f, 8f, 11.8f)
                curveToRelative(5.33f, -4.55f, 8f, -8.48f, 8f, -11.8f)
                verticalLineTo(11f)
                horizontalLineToRelative(-2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 11f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(22.54f, 2.88f)
                lineToRelative(-1.42f, -1.42f)
                lineTo(19f, 3.59f)
                lineToRelative(-2.12f, -2.13f)
                lineToRelative(-1.42f, 1.42f)
                lineTo(17.59f, 5f)
                lineToRelative(-2.13f, 2.12f)
                lineToRelative(1.42f, 1.42f)
                lineTo(19f, 6.41f)
                lineToRelative(2.12f, 2.13f)
                lineToRelative(1.42f, -1.42f)
                lineTo(20.41f, 5f)
                close()
            }
        }.build()
        return _WrongLocation!!
    }

@Suppress("ObjectPropertyName")
private var _WrongLocation: ImageVector? = null
