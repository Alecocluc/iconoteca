package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Traffic: ImageVector
    get() {
        if (_Traffic != null) {
            return _Traffic!!
        }
        _Traffic = ImageVector.Builder(
            name = "Traffic",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.96f, 10.59f)
                arcToRelative(0.514f, 0.514f, 0f, false, false, -0.5f, -0.59f)
                horizontalLineTo(17f)
                verticalLineTo(8.86f)
                arcToRelative(4.01f, 4.01f, 0f, false, false, 2.96f, -3.27f)
                arcToRelative(0.514f, 0.514f, 0f, false, false, -0.5f, -0.59f)
                horizontalLineTo(17f)
                verticalLineTo(4f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineTo(8f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(1f)
                horizontalLineTo(4.54f)
                curveToRelative(-0.31f, 0f, -0.54f, 0.28f, -0.5f, 0.59f)
                arcTo(4.01f, 4.01f, 0f, false, false, 7f, 8.86f)
                verticalLineTo(10f)
                horizontalLineTo(4.54f)
                curveToRelative(-0.31f, 0f, -0.54f, 0.28f, -0.5f, 0.59f)
                arcTo(4.01f, 4.01f, 0f, false, false, 7f, 13.86f)
                verticalLineTo(15f)
                horizontalLineTo(4.54f)
                curveToRelative(-0.31f, 0f, -0.54f, 0.28f, -0.5f, 0.59f)
                arcTo(4.01f, 4.01f, 0f, false, false, 7f, 18.86f)
                verticalLineTo(20f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(8f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-1.14f)
                arcToRelative(4.01f, 4.01f, 0f, false, false, 2.96f, -3.27f)
                arcToRelative(0.514f, 0.514f, 0f, false, false, -0.5f, -0.59f)
                horizontalLineTo(17f)
                verticalLineToRelative(-1.14f)
                arcToRelative(4.01f, 4.01f, 0f, false, false, 2.96f, -3.27f)
                close()
                moveTo(12f, 19f)
                arcToRelative(2f, 2f, 0f, true, true, -0.001f, -3.999f)
                arcTo(2f, 2f, 0f, false, true, 12f, 19f)
                close()
                moveToRelative(0f, -5f)
                arcToRelative(2f, 2f, 0f, true, true, -0.001f, -3.999f)
                arcTo(2f, 2f, 0f, false, true, 12f, 14f)
                close()
                moveToRelative(0f, -5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                curveToRelative(0f, -1.11f, 0.89f, -2f, 2f, -2f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 4f)
                close()
            }
        }.build()
        return _Traffic!!
    }

@Suppress("ObjectPropertyName")
private var _Traffic: ImageVector? = null
