package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Backup: ImageVector
    get() {
        if (_Backup != null) {
            return _Backup!!
        }
        _Backup = ImageVector.Builder(
            name = "Backup",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 11f)
                curveToRelative(0f, -3.87f, -3.13f, -7f, -7f, -7f)
                arcToRelative(6.99f, 6.99f, 0f, false, false, -6.74f, 5.15f)
                arcTo(5.49f, 5.49f, 0f, false, false, 1f, 14.5f)
                curveTo(1f, 17.54f, 3.46f, 20f, 6.5f, 20f)
                horizontalLineToRelative(12f)
                curveToRelative(2.49f, -0.01f, 4.5f, -2.03f, 4.5f, -4.52f)
                curveToRelative(0f, -2.33f, -1.75f, -4.22f, -4f, -4.48f)
                close()
                moveToRelative(-6f, 2f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                verticalLineToRelative(-2f)
                horizontalLineTo(9.21f)
                curveToRelative(-0.45f, 0f, -0.67f, -0.54f, -0.35f, -0.85f)
                lineToRelative(2.79f, -2.79f)
                curveToRelative(0.2f, -0.2f, 0.51f, -0.2f, 0.71f, 0f)
                lineToRelative(2.79f, 2.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.35f, 0.85f)
                horizontalLineTo(13f)
                close()
            }
        }.build()
        return _Backup!!
    }

@Suppress("ObjectPropertyName")
private var _Backup: ImageVector? = null
