package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonCircle12: ImageVector
    get() {
        if (_PersonCircle12 != null) {
            return _PersonCircle12!!
        }
        _PersonCircle12 = ImageVector.Builder(
            name = "PersonCircle12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 6f)
                arcTo(5f, 5f, 0f, true, true, 1f, 6f)
                arcToRelative(5f, 5f, 0f, false, true, 10f, 0f)
                close()
                moveToRelative(-6.78f, 0.26f)
                arcToRelative(0.84f, 0.84f, 0f, false, false, -0.22f, 0.55f)
                verticalLineToRelative(0.16f)
                curveToRelative(0f, 0.82f, 0.82f, 1.53f, 2f, 1.53f)
                curveToRelative(1.18f, 0f, 2f, -0.71f, 2f, -1.53f)
                verticalLineToRelative(-0.16f)
                curveToRelative(0f, -0.2f, -0.09f, -0.4f, -0.22f, -0.55f)
                arcTo(0.75f, 0.75f, 0f, false, false, 7.22f, 6f)
                horizontalLineTo(4.79f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.56f, 0.26f)
                close()
                moveTo(6f, 5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _PersonCircle12!!
    }

@Suppress("ObjectPropertyName")
private var _PersonCircle12: ImageVector? = null
