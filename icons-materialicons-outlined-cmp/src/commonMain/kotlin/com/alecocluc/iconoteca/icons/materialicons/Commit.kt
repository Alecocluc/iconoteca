package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Commit: ImageVector
    get() {
        if (_Commit != null) {
            return _Commit!!
        }
        _Commit = ImageVector.Builder(
            name = "Commit",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.9f, 11f)
                arcToRelative(5f, 5f, 0f, false, false, -9.8f, 0f)
                horizontalLineTo(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(5.1f)
                arcToRelative(5f, 5f, 0f, false, false, 9.8f, 0f)
                horizontalLineTo(22f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-5.1f)
                close()
                moveTo(12f, 15f)
                curveToRelative(-1.66f, 0f, -3f, -1.34f, -3f, -3f)
                reflectiveCurveToRelative(1.34f, -3f, 3f, -3f)
                reflectiveCurveToRelative(3f, 1.34f, 3f, 3f)
                reflectiveCurveToRelative(-1.34f, 3f, -3f, 3f)
                close()
            }
        }.build()
        return _Commit!!
    }

@Suppress("ObjectPropertyName")
private var _Commit: ImageVector? = null
