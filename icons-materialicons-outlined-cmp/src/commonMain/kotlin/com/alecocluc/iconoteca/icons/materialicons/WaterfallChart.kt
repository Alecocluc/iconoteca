package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.WaterfallChart: ImageVector
    get() {
        if (_WaterfallChart != null) {
            return _WaterfallChart!!
        }
        _WaterfallChart = ImageVector.Builder(
            name = "WaterfallChart",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 4f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(-3f)
                verticalLineTo(4f)
                close()
                moveTo(3f, 13f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(7f)
                horizontalLineTo(3f)
                verticalLineToRelative(-7f)
                close()
                moveToRelative(11f, -9f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-3f)
                verticalLineTo(4f)
                close()
                moveToRelative(-4f, 1f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-3f)
                verticalLineTo(5f)
                close()
                moveToRelative(-3f, 5f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(4f)
                horizontalLineTo(7f)
                verticalLineToRelative(-4f)
                close()
            }
        }.build()
        return _WaterfallChart!!
    }

@Suppress("ObjectPropertyName")
private var _WaterfallChart: ImageVector? = null
