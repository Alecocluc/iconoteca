package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Quickreply: ImageVector
    get() {
        if (_Quickreply != null) {
            return _Quickreply!!
        }
        _Quickreply = ImageVector.Builder(
            name = "Quickreply",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -1.99f, 0.9f, -1.99f, 2f)
                lineTo(2f, 22f)
                lineToRelative(4f, -4f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(-7f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(6f)
                verticalLineTo(4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.69f, 16f)
                horizontalLineTo(20.3f)
                lineToRelative(1.4f, -3.3f)
                curveToRelative(0.14f, -0.33f, -0.1f, -0.7f, -0.46f, -0.7f)
                horizontalLineTo(17.5f)
                curveToRelative(-0.28f, 0f, -0.5f, 0.22f, -0.5f, 0.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(19f)
                verticalLineToRelative(3.94f)
                curveToRelative(0f, 0.26f, 0.36f, 0.35f, 0.47f, 0.11f)
                lineToRelative(2.66f, -5.33f)
                arcToRelative(0.494f, 0.494f, 0f, false, false, -0.44f, -0.72f)
                close()
            }
        }.build()
        return _Quickreply!!
    }

@Suppress("ObjectPropertyName")
private var _Quickreply: ImageVector? = null
