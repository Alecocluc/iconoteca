package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.OutlinedFlag: ImageVector
    get() {
        if (_OutlinedFlag != null) {
            return _OutlinedFlag!!
        }
        _OutlinedFlag = ImageVector.Builder(
            name = "OutlinedFlag",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(14f, 6f)
                lineToRelative(-0.72f, -1.45f)
                curveToRelative(-0.17f, -0.34f, -0.52f, -0.55f, -0.9f, -0.55f)
                horizontalLineTo(6f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(15f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(5f)
                lineToRelative(0.72f, 1.45f)
                arcToRelative(1f, 1f, 0f, false, false, 0.89f, 0.55f)
                horizontalLineTo(19f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineTo(7f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(4f, 8f)
                horizontalLineToRelative(-4f)
                lineToRelative(-1f, -2f)
                horizontalLineTo(7f)
                verticalLineTo(6f)
                horizontalLineToRelative(5f)
                lineToRelative(1f, 2f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(6f)
                close()
            }
        }.build()
        return _OutlinedFlag!!
    }

@Suppress("ObjectPropertyName")
private var _OutlinedFlag: ImageVector? = null
