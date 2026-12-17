package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableMoveAbove24: ImageVector
    get() {
        if (_TableMoveAbove24 != null) {
            return _TableMoveAbove24!!
        }
        _TableMoveAbove24 = ImageVector.Builder(
            name = "TableMoveAbove24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.25f, 4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(16.5f)
                close()
                moveToRelative(0.53f, 5.22f)
                curveToRelative(0.14f, 0.14f, 0.22f, 0.33f, 0.22f, 0.53f)
                verticalLineToRelative(4.25f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(4.25f)
                curveToRelative(0.2f, 0f, 0.39f, 0.08f, 0.53f, 0.22f)
                close()
                moveTo(14.5f, 14.5f)
                verticalLineToRelative(-4.02f)
                curveToRelative(-0.25f, 0.04f, -0.5f, 0.02f, -0.75f, -0.05f)
                verticalLineToRelative(0.82f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, -3.5f, 0f)
                verticalLineToRelative(-0.82f)
                curveToRelative(-0.24f, 0.07f, -0.5f, 0.09f, -0.75f, 0.05f)
                verticalLineToRelative(4.02f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(-5f, 1.5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(-5f)
                close()
                moveTo(8f, 14.5f)
                verticalLineToRelative(-5f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(4.25f)
                horizontalLineToRelative(5f)
                close()
                moveTo(3f, 16f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(5f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(16f)
                close()
                moveToRelative(13f, 0f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(1.75f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(16f)
                verticalLineToRelative(-5f)
                close()
                moveToRelative(-1.19f, -6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 0.06f)
                lineToRelative(-1f, -0.89f)
                verticalLineToRelative(2.83f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(8.42f)
                lineToRelative(-1f, 0.9f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1f, -1.13f)
                lineToRelative(2.25f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1f, 0f)
                lineToRelative(2.25f, 2f)
                curveToRelative(0.3f, 0.27f, 0.34f, 0.75f, 0.06f, 1.06f)
                close()
            }
        }.build()
        return _TableMoveAbove24!!
    }

@Suppress("ObjectPropertyName")
private var _TableMoveAbove24: ImageVector? = null
