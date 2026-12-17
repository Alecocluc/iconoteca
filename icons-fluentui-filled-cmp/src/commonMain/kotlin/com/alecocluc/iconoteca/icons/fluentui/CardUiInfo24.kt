package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CardUiInfo24: ImageVector
    get() {
        if (_CardUiInfo24 != null) {
            return _CardUiInfo24!!
        }
        _CardUiInfo24 = ImageVector.Builder(
            name = "CardUiInfo24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 9f)
                arcToRelative(7f, 7f, 0f, true, true, 0f, 14f)
                arcToRelative(7f, 7f, 0f, false, true, 0f, -14f)
                close()
                moveToRelative(0f, 6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
                moveTo(13.75f, 2f)
                curveTo(15.55f, 2f, 17f, 3.46f, 17f, 5.25f)
                verticalLineToRelative(2.81f)
                arcTo(8f, 8f, 0f, false, false, 8.06f, 17f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 13.75f)
                verticalLineToRelative(-8.5f)
                curveTo(2f, 3.45f, 3.46f, 2f, 5.25f, 2f)
                horizontalLineToRelative(8.5f)
                close()
                moveTo(16f, 12.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveTo(5.75f, 9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-2.5f)
                close()
                moveToRelative(0f, -3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-7.5f)
                close()
            }
        }.build()
        return _CardUiInfo24!!
    }

@Suppress("ObjectPropertyName")
private var _CardUiInfo24: ImageVector? = null
