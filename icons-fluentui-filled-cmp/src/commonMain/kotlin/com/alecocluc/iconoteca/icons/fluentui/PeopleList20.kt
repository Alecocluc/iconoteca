package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleList20: ImageVector
    get() {
        if (_PeopleList20 != null) {
            return _PeopleList20!!
        }
        _PeopleList20 = ImageVector.Builder(
            name = "PeopleList20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.75f, 10f)
                arcToRelative(3.25f, 3.25f, 0f, true, false, 0f, -6.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0f, 6.5f)
                close()
                moveToRelative(3.75f, 2.5f)
                curveToRelative(0f, -0.48f, 0.23f, -0.91f, 0.58f, -1.18f)
                arcTo(2f, 2f, 0f, false, false, 10f, 11f)
                horizontalLineTo(3.5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                reflectiveCurveToRelative(0f, 4f, 5.25f, 4f)
                curveToRelative(1.95f, 0f, 3.18f, -0.55f, 3.95f, -1.25f)
                curveToRelative(0.05f, -0.09f, 0.11f, -0.17f, 0.18f, -0.25f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -2f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.38f, -1f)
                close()
                moveToRelative(6.5f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
                moveTo(12f, 12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-6f)
                close()
            }
        }.build()
        return _PeopleList20!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleList20: ImageVector? = null
