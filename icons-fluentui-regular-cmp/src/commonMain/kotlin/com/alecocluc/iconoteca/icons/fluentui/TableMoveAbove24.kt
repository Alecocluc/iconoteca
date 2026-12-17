package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableMoveAbove24: ImageVector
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
                moveToRelative(0f, 4f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineToRelative(-8.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(4.27f)
                arcTo(1.75f, 1.75f, 0f, false, false, 10f, 10.48f)
                verticalLineTo(14f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-3.52f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 1.98f, -1.98f)
                horizontalLineToRelative(4.27f)
                close()
                moveTo(8.5f, 10f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(0f, 5.5f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(2.25f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(5.5f, 4f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(1.5f, 0f)
                horizontalLineToRelative(2.25f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(15.5f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(0f, -9.5f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(-0.69f, -0.75f)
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
