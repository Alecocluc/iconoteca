package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleCommunication48: ImageVector
    get() {
        if (_PeopleCommunication48 != null) {
            return _PeopleCommunication48!!
        }
        _PeopleCommunication48 = ImageVector.Builder(
            name = "PeopleCommunication48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(26.22f, 27.22f)
                arcToRelative(11f, 11f, 0f, false, true, 15.56f, 15.56f)
                arcTo(1.25f, 1.25f, 0f, false, true, 40f, 41f)
                arcToRelative(8.5f, 8.5f, 0f, true, false, -12.02f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.77f, 1.77f)
                arcToRelative(11f, 11f, 0f, false, true, 0f, -15.56f)
                close()
                moveToRelative(3.18f, 3.18f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 9.2f, 9.2f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.77f, -1.77f)
                arcToRelative(4f, 4f, 0f, true, false, -5.66f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.77f, 1.77f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 0f, -9.2f)
                close()
                moveTo(25.25f, 25f)
                curveToRelative(0.14f, 0f, 0.28f, 0f, 0.42f, 0.02f)
                arcToRelative(12.97f, 12.97f, 0f, false, false, -4.24f, 13.32f)
                curveToRelative(-1.5f, 0.41f, -3.28f, 0.66f, -5.43f, 0.66f)
                curveToRelative(-13f, 0f, -13f, -9f, -13f, -9f)
                verticalLineToRelative(-1.25f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6.75f, 25f)
                horizontalLineToRelative(18.5f)
                close()
                moveTo(16f, 6f)
                arcToRelative(8f, 8f, 0f, true, true, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                close()
                moveToRelative(18f, 4f)
                arcToRelative(6f, 6f, 0f, true, true, 0f, 12f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                close()
            }
        }.build()
        return _PeopleCommunication48!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleCommunication48: ImageVector? = null
