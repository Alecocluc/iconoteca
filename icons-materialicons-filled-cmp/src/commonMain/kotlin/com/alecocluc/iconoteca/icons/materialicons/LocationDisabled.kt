package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.LocationDisabled: ImageVector
    get() {
        if (_LocationDisabled != null) {
            return _LocationDisabled!!
        }
        _LocationDisabled = ImageVector.Builder(
            name = "LocationDisabled",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.94f, 11f)
                arcTo(8.994f, 8.994f, 0f, false, false, 13f, 3.06f)
                verticalLineTo(1f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2.06f)
                curveToRelative(-1.13f, 0.12f, -2.19f, 0.46f, -3.16f, 0.97f)
                lineToRelative(1.5f, 1.5f)
                arcTo(6.995f, 6.995f, 0f, false, true, 19f, 12f)
                curveToRelative(0f, 0.94f, -0.19f, 1.84f, -0.52f, 2.65f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(0.5f, -0.96f, 0.84f, -2.02f, 0.97f, -3.15f)
                horizontalLineTo(23f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-2.06f)
                close()
                moveTo(3f, 4.27f)
                lineToRelative(2.04f, 2.04f)
                arcTo(8.914f, 8.914f, 0f, false, false, 3.06f, 11f)
                horizontalLineTo(1f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2.06f)
                arcTo(8.994f, 8.994f, 0f, false, false, 11f, 20.94f)
                verticalLineTo(23f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2.06f)
                curveToRelative(1.77f, -0.2f, 3.38f, -0.91f, 4.69f, -1.98f)
                lineTo(19.73f, 21f)
                lineTo(21f, 19.73f)
                lineTo(4.27f, 3f)
                lineTo(3f, 4.27f)
                close()
                moveToRelative(13.27f, 13.27f)
                arcToRelative(6.995f, 6.995f, 0f, false, true, -9.81f, -9.81f)
                lineToRelative(9.81f, 9.81f)
                close()
            }
        }.build()
        return _LocationDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _LocationDisabled: ImageVector? = null
