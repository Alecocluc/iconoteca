package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.PeopleCommunity32: ImageVector
    get() {
        if (_PeopleCommunity32 != null) {
            return _PeopleCommunity32!!
        }
        _PeopleCommunity32 = ImageVector.Builder(
            name = "PeopleCommunity32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 4f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
                moveToRelative(-4.5f, 3.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -9f, 0f)
                close()
                moveTo(6f, 7f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
                moveToRelative(-4f, 3f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(21f, 0f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                close()
                moveToRelative(3f, -4f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(10f, 16.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, -2.5f)
                horizontalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineTo(22f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineToRelative(-5.5f)
                close()
                moveToRelative(2.5f, -1.5f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineTo(22f)
                arcToRelative(5f, 5f, 0f, false, false, 10f, 0f)
                verticalLineToRelative(-5.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(-3.41f, 0.7f)
                curveToRelative(-0.06f, 0.26f, -0.09f, 0.53f, -0.09f, 0.8f)
                verticalLineToRelative(0.27f)
                lineToRelative(-4.89f, 1.3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.06f, 1.84f)
                lineToRelative(0.9f, 3.38f)
                arcToRelative(5f, 5f, 0f, false, false, 6.78f, 3.32f)
                curveToRelative(0.24f, 0.27f, 0.49f, 0.52f, 0.76f, 0.75f)
                arcToRelative(6f, 6f, 0f, false, true, -8.5f, -3.8f)
                lineToRelative(-0.9f, -3.39f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 1.76f, -3.06f)
                lineToRelative(5.24f, -1.4f)
                close()
                moveToRelative(11.42f, 11.66f)
                arcToRelative(6.02f, 6.02f, 0f, false, false, 8.5f, -3.8f)
                lineToRelative(0.9f, -3.39f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -1.76f, -3.06f)
                lineToRelative(-5.24f, -1.4f)
                curveToRelative(0.06f, 0.25f, 0.09f, 0.52f, 0.09f, 0.79f)
                verticalLineToRelative(0.27f)
                lineToRelative(4.89f, 1.3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.06f, 1.84f)
                lineToRelative(-0.9f, 3.38f)
                arcToRelative(5f, 5f, 0f, false, true, -6.78f, 3.32f)
                curveToRelative(-0.23f, 0.27f, -0.49f, 0.52f, -0.76f, 0.75f)
                close()
            }
        }.build()
        return _PeopleCommunity32!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleCommunity32: ImageVector? = null
