package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PositionToBack24: ImageVector
    get() {
        if (_PositionToBack24 != null) {
            return _PositionToBack24!!
        }
        _PositionToBack24 = ImageVector.Builder(
            name = "PositionToBack24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 11f)
                horizontalLineToRelative(1.25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 11f, 7.25f)
                verticalLineTo(6f)
                horizontalLineToRelative(3.75f)
                curveTo(16.55f, 6f, 18f, 7.46f, 18f, 9.25f)
                verticalLineTo(13f)
                horizontalLineToRelative(-1.25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 13f, 16.75f)
                verticalLineTo(18f)
                horizontalLineTo(9.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 6f, 14.75f)
                verticalLineTo(11f)
                close()
                moveTo(1f, 3.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 3.75f, 1f)
                horizontalLineToRelative(3.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 10f, 3.75f)
                verticalLineToRelative(3.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 7.25f, 10f)
                horizontalLineToRelative(-3.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 1f, 7.25f)
                verticalLineToRelative(-3.5f)
                close()
                moveTo(3.75f, 2.5f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-3.5f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineToRelative(-3.5f)
                close()
                moveTo(14f, 16.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 16.75f, 14f)
                horizontalLineToRelative(3.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 23f, 16.75f)
                verticalLineToRelative(3.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 20.25f, 23f)
                horizontalLineToRelative(-3.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 14f, 20.25f)
                verticalLineToRelative(-3.5f)
                close()
                moveToRelative(2.75f, -1.25f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-3.5f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineToRelative(-3.5f)
                close()
            }
        }.build()
        return _PositionToBack24!!
    }

@Suppress("ObjectPropertyName")
private var _PositionToBack24: ImageVector? = null
