package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Trello: ImageVector
    get() {
        if (_Trello != null) {
            return _Trello!!
        }
        _Trello = ImageVector.Builder(
            name = "Trello",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.147f, 0f)
                horizontalLineTo(2.853f)
                arcTo(2.86f, 2.86f, 0f, false, false, 0f, 2.853f)
                verticalLineToRelative(18.294f)
                arcTo(2.86f, 2.86f, 0f, false, false, 2.853f, 24f)
                horizontalLineToRelative(18.294f)
                arcTo(2.86f, 2.86f, 0f, false, false, 24f, 21.147f)
                verticalLineTo(2.853f)
                arcTo(2.86f, 2.86f, 0f, false, false, 21.147f, 0f)
                close()
                moveTo(10.34f, 17.287f)
                arcToRelative(0.953f, 0.953f, 0f, false, true, -0.953f, 0.953f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.954f, 0.954f, 0f, false, true, -0.954f, -0.953f)
                verticalLineTo(5.38f)
                arcToRelative(0.953f, 0.953f, 0f, false, true, 0.954f, -0.953f)
                horizontalLineToRelative(4f)
                arcToRelative(0.954f, 0.954f, 0f, false, true, 0.953f, 0.953f)
                close()
                moveToRelative(9.233f, -5.467f)
                arcToRelative(0.944f, 0.944f, 0f, false, true, -0.953f, 0.947f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.947f, 0.947f, 0f, false, true, -0.953f, -0.947f)
                verticalLineTo(5.38f)
                arcToRelative(0.953f, 0.953f, 0f, false, true, 0.953f, -0.953f)
                horizontalLineToRelative(4f)
                arcToRelative(0.954f, 0.954f, 0f, false, true, 0.953f, 0.953f)
                close()
            }
        }.build()
        return _Trello!!
    }

@Suppress("ObjectPropertyName")
private var _Trello: ImageVector? = null
