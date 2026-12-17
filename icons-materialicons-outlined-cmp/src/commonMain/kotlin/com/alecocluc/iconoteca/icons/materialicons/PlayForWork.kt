package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.PlayForWork: ImageVector
    get() {
        if (_PlayForWork != null) {
            return _PlayForWork!!
        }
        _PlayForWork = ImageVector.Builder(
            name = "PlayForWork",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 5f)
                verticalLineToRelative(5.59f)
                horizontalLineTo(7.5f)
                lineToRelative(4.5f, 4.5f)
                lineToRelative(4.5f, -4.5f)
                horizontalLineTo(13f)
                verticalLineTo(5f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(-5f, 9f)
                curveToRelative(0f, 3.31f, 2.69f, 6f, 6f, 6f)
                reflectiveCurveToRelative(6f, -2.69f, 6f, -6f)
                horizontalLineToRelative(-2f)
                curveToRelative(0f, 2.21f, -1.79f, 4f, -4f, 4f)
                reflectiveCurveToRelative(-4f, -1.79f, -4f, -4f)
                horizontalLineTo(6f)
                close()
            }
        }.build()
        return _PlayForWork!!
    }

@Suppress("ObjectPropertyName")
private var _PlayForWork: ImageVector? = null
