package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleAudience20: ImageVector
    get() {
        if (_PeopleAudience20 != null) {
            return _PeopleAudience20!!
        }
        _PeopleAudience20 = ImageVector.Builder(
            name = "PeopleAudience20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.21f, 5.22f)
                arcToRelative(2.23f, 2.23f, 0f, true, false, -4.45f, 0f)
                arcToRelative(2.23f, 2.23f, 0f, false, false, 4.45f, 0f)
                close()
                moveTo(2.51f, 12f)
                horizontalLineToRelative(3f)
                verticalLineTo(8.83f)
                curveToRelative(0.03f, -0.3f, 0.12f, -0.57f, 0.26f, -0.82f)
                horizontalLineTo(3.02f)
                lineToRelative(-0.12f, 0.01f)
                arcToRelative(1f, 1f, 0f, false, false, -0.88f, 1f)
                verticalLineToRelative(2.48f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                close()
                moveTo(18f, 11.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-3.02f)
                verticalLineTo(8.87f)
                curveToRelative(-0.02f, -0.31f, -0.12f, -0.6f, -0.26f, -0.86f)
                horizontalLineToRelative(2.78f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 0.89f)
                verticalLineToRelative(2.6f)
                close()
                moveToRelative(-4.52f, -2.6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -0.89f)
                horizontalLineTo(7.5f)
                lineToRelative(-0.11f, 0.01f)
                arcToRelative(1f, 1f, 0f, false, false, -0.89f, 1f)
                verticalLineTo(12f)
                horizontalLineToRelative(6.97f)
                verticalLineTo(8.9f)
                close()
                moveToRelative(1.5f, -5.28f)
                arcToRelative(1.91f, 1.91f, 0f, true, true, 0f, 3.82f)
                arcToRelative(1.91f, 1.91f, 0f, false, true, 0f, -3.82f)
                close()
                moveTo(6.93f, 5.53f)
                arcToRelative(1.91f, 1.91f, 0f, true, false, -3.83f, 0f)
                arcToRelative(1.91f, 1.91f, 0f, false, false, 3.83f, 0f)
                close()
                moveTo(2.5f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(1f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 17f)
                horizontalLineToRelative(11f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-15f)
                close()
            }
        }.build()
        return _PeopleAudience20!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleAudience20: ImageVector? = null
