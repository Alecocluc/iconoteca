package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonCircle12: ImageVector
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
                moveTo(4.22f, 6.26f)
                arcTo(0.75f, 0.75f, 0f, false, true, 4.78f, 6f)
                horizontalLineToRelative(2.44f)
                curveToRelative(0.24f, 0f, 0.43f, 0.12f, 0.56f, 0.26f)
                curveToRelative(0.13f, 0.15f, 0.22f, 0.35f, 0.22f, 0.55f)
                verticalLineToRelative(0.16f)
                curveToRelative(0f, 0.82f, -0.82f, 1.53f, -2f, 1.53f)
                curveToRelative(-1.18f, 0f, -2f, -0.71f, -2f, -1.53f)
                verticalLineToRelative(-0.16f)
                curveToRelative(0f, -0.2f, 0.09f, -0.4f, 0.22f, -0.55f)
                close()
                moveTo(6f, 5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(0f, 6f)
                arcTo(5f, 5f, 0f, true, false, 6f, 1f)
                arcToRelative(5f, 5f, 0f, false, false, 0f, 10f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(4f, 4f, 0f, true, true, 0f, -8f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                close()
            }
        }.build()
        return _PersonCircle12!!
    }

@Suppress("ObjectPropertyName")
private var _PersonCircle12: ImageVector? = null
