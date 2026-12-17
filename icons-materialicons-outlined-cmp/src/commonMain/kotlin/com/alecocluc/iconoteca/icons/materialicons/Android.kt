package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Android: ImageVector
    get() {
        if (_Android != null) {
            return _Android!!
        }
        _Android = ImageVector.Builder(
            name = "Android",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(17.6f, 9.48f)
                lineToRelative(1.84f, -3.18f)
                curveToRelative(0.16f, -0.31f, 0.04f, -0.69f, -0.26f, -0.85f)
                arcToRelative(0.637f, 0.637f, 0f, false, false, -0.83f, 0.22f)
                lineToRelative(-1.88f, 3.24f)
                arcToRelative(11.463f, 11.463f, 0f, false, false, -8.94f, 0f)
                lineTo(5.65f, 5.67f)
                arcToRelative(0.643f, 0.643f, 0f, false, false, -0.87f, -0.2f)
                curveToRelative(-0.28f, 0.18f, -0.37f, 0.54f, -0.22f, 0.83f)
                lineTo(6.4f, 9.48f)
                arcTo(10.78f, 10.78f, 0f, false, false, 1f, 18f)
                horizontalLineToRelative(22f)
                arcToRelative(10.78f, 10.78f, 0f, false, false, -5.4f, -8.52f)
                close()
                moveTo(7f, 15.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, 2.5f)
                close()
                moveToRelative(10f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, 2.5f)
                close()
            }
        }.build()
        return _Android!!
    }

@Suppress("ObjectPropertyName")
private var _Android: ImageVector? = null
