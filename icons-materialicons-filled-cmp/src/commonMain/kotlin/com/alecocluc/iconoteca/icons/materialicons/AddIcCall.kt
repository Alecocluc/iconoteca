package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.AddIcCall: ImageVector
    get() {
        if (_AddIcCall != null) {
            return _AddIcCall!!
        }
        _AddIcCall = ImageVector.Builder(
            name = "AddIcCall",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 15.5f)
                curveToRelative(-1.25f, 0f, -2.45f, -0.2f, -3.57f, -0.57f)
                arcToRelative(1.02f, 1.02f, 0f, false, false, -1.02f, 0.24f)
                lineToRelative(-2.2f, 2.2f)
                arcToRelative(15.045f, 15.045f, 0f, false, true, -6.59f, -6.59f)
                lineToRelative(2.2f, -2.21f)
                arcToRelative(0.96f, 0.96f, 0f, false, false, 0.25f, -1f)
                arcTo(11.36f, 11.36f, 0f, false, true, 8.5f, 4f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineTo(4f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                curveToRelative(0f, 9.39f, 7.61f, 17f, 17f, 17f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-3.5f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                close()
                moveTo(21f, 6f)
                horizontalLineToRelative(-3f)
                verticalLineTo(3f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(2f)
                verticalLineTo(8f)
                horizontalLineToRelative(3f)
                close()
            }
        }.build()
        return _AddIcCall!!
    }

@Suppress("ObjectPropertyName")
private var _AddIcCall: ImageVector? = null
