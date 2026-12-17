package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.People48: ImageVector
    get() {
        if (_People48 != null) {
            return _People48!!
        }
        _People48 = ImageVector.Builder(
            name = "People48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 24f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, -16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
                moveToRelative(18f, 0f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, -12f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                close()
                moveTo(6.75f, 27f)
                arcTo(3.75f, 3.75f, 0f, false, false, 3f, 30.75f)
                verticalLineTo(32f)
                reflectiveCurveToRelative(0f, 9f, 13f, 9f)
                reflectiveCurveToRelative(13f, -9f, 13f, -9f)
                verticalLineToRelative(-1.25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 25.25f, 27f)
                horizontalLineTo(6.75f)
                close()
                moveToRelative(21.92f, 11.09f)
                curveToRelative(1.38f, 0.56f, 3.12f, 0.91f, 5.33f, 0.91f)
                curveToRelative(10.5f, 0f, 10.5f, -8f, 10.5f, -8f)
                verticalLineToRelative(-0.25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 40.75f, 27f)
                horizontalLineTo(29.6f)
                curveToRelative(0.86f, 1f, 1.39f, 2.32f, 1.39f, 3.75f)
                verticalLineToRelative(1.35f)
                arcToRelative(5.66f, 5.66f, 0f, false, true, -0.04f, 0.58f)
                arcToRelative(10.68f, 10.68f, 0f, false, true, -2.28f, 5.4f)
                close()
            }
        }.build()
        return _People48!!
    }

@Suppress("ObjectPropertyName")
private var _People48: ImageVector? = null
