package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Blinds: ImageVector
    get() {
        if (_Blinds != null) {
            return _Blinds!!
        }
        _Blinds = ImageVector.Builder(
            name = "Blinds",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 19f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(6f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(14f)
                horizontalLineTo(3f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(18f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-1f)
                close()
                moveTo(16f, 9f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                verticalLineTo(9f)
                close()
                moveToRelative(-2f, 2f)
                horizontalLineTo(6f)
                verticalLineTo(9f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(4f, -4f)
                horizontalLineToRelative(-2f)
                verticalLineTo(5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(-4f, -2f)
                verticalLineToRelative(2f)
                horizontalLineTo(6f)
                verticalLineTo(5f)
                horizontalLineToRelative(8f)
                close()
                moveTo(6f, 19f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(1.82f)
                arcTo(1.746f, 1.746f, 0f, false, false, 15f, 18f)
                arcToRelative(1.746f, 1.746f, 0f, false, false, 1f, -3.18f)
                verticalLineTo(13f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(6f)
                horizontalLineTo(6f)
                close()
            }
        }.build()
        return _Blinds!!
    }

@Suppress("ObjectPropertyName")
private var _Blinds: ImageVector? = null
