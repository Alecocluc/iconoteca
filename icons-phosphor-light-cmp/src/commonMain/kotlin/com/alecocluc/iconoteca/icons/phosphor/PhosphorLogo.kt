package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.PhosphorLogo: ImageVector
    get() {
        if (_PhosphorLogo != null) {
            return _PhosphorLogo!!
        }
        _PhosphorLogo = ImageVector.Builder(
            name = "PhosphorLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(144f, 26f)
                horizontalLineTo(64f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(160f)
                arcToRelative(78.09f, 78.09f, 0f, false, false, 78f, 78f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(166f)
                horizontalLineToRelative(2f)
                arcToRelative(70f, 70f, 0f, false, false, 0f, -140f)
                close()
                moveTo(70f, 54.91f)
                lineTo(125.74f, 154f)
                horizontalLineTo(70f)
                close()
                moveToRelative(60f, 82.19f)
                lineTo(74.26f, 38f)
                horizontalLineTo(130f)
                close()
                moveTo(70.28f, 166f)
                horizontalLineTo(130f)
                verticalLineToRelative(59.73f)
                arcTo(66.1f, 66.1f, 0f, false, true, 70.28f, 166f)
                close()
                moveTo(144f, 154f)
                horizontalLineToRelative(-2f)
                verticalLineTo(38f)
                horizontalLineToRelative(2f)
                arcToRelative(58f, 58f, 0f, false, true, 0f, 116f)
                close()
            }
        }.build()
        return _PhosphorLogo!!
    }

@Suppress("ObjectPropertyName")
private var _PhosphorLogo: ImageVector? = null
