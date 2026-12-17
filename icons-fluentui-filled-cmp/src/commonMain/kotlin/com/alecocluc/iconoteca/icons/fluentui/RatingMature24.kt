package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.RatingMature24: ImageVector
    get() {
        if (_RatingMature24 != null) {
            return _RatingMature24!!
        }
        _RatingMature24 = ImageVector.Builder(
            name = "RatingMature24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(6.25f)
                close()
                moveToRelative(5.83f, 2.02f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.33f, 0.48f)
                verticalLineToRelative(6.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.5f, 0f)
                verticalLineToRelative(-4.43f)
                lineToRelative(2.42f, 2.91f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.16f, 0f)
                lineToRelative(2.42f, -2.9f)
                verticalLineToRelative(4.42f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.5f, 0f)
                verticalLineToRelative(-6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.33f, -0.48f)
                lineTo(12f, 12.07f)
                lineToRelative(-3.17f, -3.8f)
                close()
            }
        }.build()
        return _RatingMature24!!
    }

@Suppress("ObjectPropertyName")
private var _RatingMature24: ImageVector? = null
