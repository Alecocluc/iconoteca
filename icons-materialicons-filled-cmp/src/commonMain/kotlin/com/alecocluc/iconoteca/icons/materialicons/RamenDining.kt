package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.RamenDining: ImageVector
    get() {
        if (_RamenDining != null) {
            return _RamenDining!!
        }
        _RamenDining = ImageVector.Builder(
            name = "RamenDining",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 6f)
                horizontalLineTo(8f)
                verticalLineTo(4.65f)
                lineToRelative(1f, -0.12f)
                verticalLineTo(6f)
                close()
                moveToRelative(0f, 6f)
                horizontalLineTo(8f)
                verticalLineTo(7f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(5f)
                close()
                moveTo(6f, 7f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(5f)
                horizontalLineTo(6f)
                verticalLineTo(7f)
                close()
                moveToRelative(0f, -2.12f)
                lineToRelative(1f, -0.12f)
                verticalLineTo(6f)
                horizontalLineTo(6f)
                verticalLineTo(4.88f)
                close()
                moveTo(22f, 3f)
                verticalLineTo(2f)
                lineTo(5f, 4f)
                verticalLineToRelative(8f)
                horizontalLineTo(2f)
                curveToRelative(0f, 3.69f, 2.47f, 6.86f, 6f, 8.25f)
                verticalLineTo(22f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-1.75f)
                curveToRelative(3.53f, -1.39f, 6f, -4.56f, 6f, -8.25f)
                horizontalLineTo(10f)
                verticalLineTo(7f)
                horizontalLineToRelative(12f)
                verticalLineTo(6f)
                horizontalLineTo(10f)
                verticalLineTo(4.41f)
                lineTo(22f, 3f)
                close()
            }
        }.build()
        return _RamenDining!!
    }

@Suppress("ObjectPropertyName")
private var _RamenDining: ImageVector? = null
