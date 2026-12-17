package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SlideTextPerson48: ImageVector
    get() {
        if (_SlideTextPerson48 != null) {
            return _SlideTextPerson48!!
        }
        _SlideTextPerson48 = ImageVector.Builder(
            name = "SlideTextPerson48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.25f, 16f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(9.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-9.5f)
                close()
                moveTo(12f, 23.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(17.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.17f, 1.68f)
                curveToRelative(-0.2f, 0.2f, -0.38f, 0.42f, -0.55f, 0.65f)
                curveToRelative(-0.18f, 0.1f, -0.4f, 0.17f, -0.62f, 0.17f)
                horizontalLineToRelative(-17.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
                moveTo(26.23f, 37.5f)
                horizontalLineTo(8.75f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineToRelative(-22.5f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(30.5f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(10.89f)
                arcTo(6.98f, 6.98f, 0f, false, true, 44f, 29f)
                verticalLineTo(12.75f)
                arcTo(4.75f, 4.75f, 0f, false, false, 39.25f, 8f)
                horizontalLineTo(8.75f)
                arcTo(4.75f, 4.75f, 0f, false, false, 4f, 12.75f)
                verticalLineToRelative(22.5f)
                arcTo(4.75f, 4.75f, 0f, false, false, 8.75f, 40f)
                horizontalLineToRelative(17.27f)
                arcToRelative(7.83f, 7.83f, 0f, false, true, -0.02f, -0.5f)
                verticalLineTo(39f)
                arcToRelative(5f, 5f, 0f, false, true, 0.23f, -1.5f)
                close()
                moveTo(12f, 30.25f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(13.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-13.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
                moveTo(42f, 29f)
                arcToRelative(5f, 5f, 0f, true, true, -10f, 0f)
                arcToRelative(5f, 5f, 0f, false, true, 10f, 0f)
                close()
                moveToRelative(4f, 10.5f)
                curveToRelative(0f, 3.5f, -3.15f, 6.5f, -9f, 6.5f)
                reflectiveCurveToRelative(-9f, -3f, -9f, -6.5f)
                verticalLineTo(39f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(12f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(0.5f)
                close()
            }
        }.build()
        return _SlideTextPerson48!!
    }

@Suppress("ObjectPropertyName")
private var _SlideTextPerson48: ImageVector? = null
