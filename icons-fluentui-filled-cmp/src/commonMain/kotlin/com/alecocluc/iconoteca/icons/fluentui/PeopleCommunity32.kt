package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleCommunity32: ImageVector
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
                moveTo(11.5f, 7.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -9f, 0f)
                close()
                moveTo(6f, 6f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(20f, 0f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(8.5f, 16.5f)
                curveToRelative(0f, -0.22f, 0.02f, -0.44f, 0.05f, -0.65f)
                lineToRelative(-4.7f, 1.26f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -1.76f, 3.06f)
                lineToRelative(0.9f, 3.38f)
                arcToRelative(6f, 6f, 0f, false, false, 8f, 4.03f)
                arcTo(7.48f, 7.48f, 0f, false, true, 8.5f, 22f)
                verticalLineToRelative(-5.5f)
                close()
                moveToRelative(15f, 5.5f)
                curveToRelative(0f, 2.22f, -0.96f, 4.2f, -2.49f, 5.58f)
                arcToRelative(6f, 6f, 0f, false, false, 8f, -4.03f)
                lineToRelative(0.9f, -3.38f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -1.77f, -3.06f)
                lineToRelative(-4.7f, -1.26f)
                curveToRelative(0.04f, 0.21f, 0.06f, 0.43f, 0.06f, 0.65f)
                verticalLineTo(22f)
                close()
                moveToRelative(-11f, -8f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, 2.5f)
                verticalLineTo(22f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineToRelative(-5.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                horizontalLineToRelative(-7f)
                close()
            }
        }.build()
        return _PeopleCommunity32!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleCommunity32: ImageVector? = null
